package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackTemplateAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackTemplateAllocationStore store = FallbackTemplateAllocationStores.newMemoryFallbackTemplateAllocationStore();
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("code-800", "name-763");
        store.save(item);
        FallbackTemplateAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
