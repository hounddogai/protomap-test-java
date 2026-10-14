package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRemeasurementTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRemeasurementTemplateStore store = FallbackRemeasurementTemplateStores.newMemoryFallbackRemeasurementTemplateStore();
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("code-671", "label-987");
        store.save(item);
        FallbackRemeasurementTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
