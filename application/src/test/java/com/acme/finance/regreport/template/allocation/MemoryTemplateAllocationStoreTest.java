package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateAllocationStore store = TemplateAllocationStores.newMemoryTemplateAllocationStore();
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        store.save(item);
        TemplateAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
