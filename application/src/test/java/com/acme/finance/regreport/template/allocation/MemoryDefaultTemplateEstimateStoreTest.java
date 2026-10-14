package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTemplateEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTemplateEstimateStore store = DefaultTemplateEstimateStores.newMemoryDefaultTemplateEstimateStore();
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        store.save(item);
        DefaultTemplateEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
