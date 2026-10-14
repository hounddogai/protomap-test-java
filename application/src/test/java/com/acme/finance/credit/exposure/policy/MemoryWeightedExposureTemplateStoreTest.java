package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedExposureTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedExposureTemplateStore store = WeightedExposureTemplateStores.newMemoryWeightedExposureTemplateStore();
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("code-185", "label-720");
        store.save(item);
        WeightedExposureTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
