package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveTemplateEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveTemplateEstimateStore store = AdaptiveTemplateEstimateStores.newMemoryAdaptiveTemplateEstimateStore();
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        store.save(item);
        AdaptiveTemplateEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
