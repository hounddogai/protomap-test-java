package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedTemplateBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedTemplateBaselineStore store = WeightedTemplateBaselineStores.newMemoryWeightedTemplateBaselineStore();
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("code-149", "label-277");
        store.save(item);
        WeightedTemplateBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
