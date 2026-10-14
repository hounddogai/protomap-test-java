package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingRollupStore store = WithholdingRollupStores.newMemoryWithholdingRollupStore();
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        store.save(item);
        WithholdingRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
