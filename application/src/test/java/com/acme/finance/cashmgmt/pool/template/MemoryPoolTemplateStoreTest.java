package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolTemplateStore store = PoolTemplateStores.newMemoryPoolTemplateStore();
        PoolTemplate item = PoolTemplates.newPoolTemplate("code-485", "label-842");
        store.save(item);
        PoolTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
