package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalRightOfUseMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalRightOfUseMappingStore store = RegionalRightOfUseMappingStores.newMemoryRegionalRightOfUseMappingStore();
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("code-638", "label-949");
        store.save(item);
        RegionalRightOfUseMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
