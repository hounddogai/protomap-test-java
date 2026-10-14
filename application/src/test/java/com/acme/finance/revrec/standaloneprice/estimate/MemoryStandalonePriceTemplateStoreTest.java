package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceTemplateStore store = StandalonePriceTemplateStores.newMemoryStandalonePriceTemplateStore();
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("code-324", "label-447");
        store.save(item);
        StandalonePriceTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
