/*
 * SPDX-FileCopyrightText: 2025 Taylor Riggan
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package es.upm.fi.oeg.oops;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import org.apache.jena.rdf.model.Resource;

/**
 * Jackson serializer for Jena {@link Resource} objects.
 *
 * Without this, Jackson attempts default bean serialization on Resource,
 * which calls {@code getId()} — a method that throws
 * {@link UnsupportedOperationException} for named (non-blank-node) resources.
 *
 * @see OntResourceSerializer for the OntResource subtype
 */
public class ResourceSerializer extends StdSerializer<Resource> {

    public ResourceSerializer() {
        this(null);
    }

    public ResourceSerializer(final Class<Resource> type) {
        super(type);
    }

    @Override
    public void serialize(final Resource value, final JsonGenerator jGen, final SerializerProvider provider)
            throws IOException {
        jGen.writeStartObject();
        if (value.isURIResource()) {
            jGen.writeStringField("uri", value.getURI());
        } else if (value.isAnon()) {
            jGen.writeStringField("blankNode", value.getId().getLabelString());
        }
        jGen.writeEndObject();
    }
}
