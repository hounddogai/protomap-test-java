package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusTemplateStore store = NexusTemplateStores.newMemoryNexusTemplateStore();
        NexusTemplate item = NexusTemplates.newNexusTemplate("code-598", "name-930");
        store.save(item);
        NexusTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
