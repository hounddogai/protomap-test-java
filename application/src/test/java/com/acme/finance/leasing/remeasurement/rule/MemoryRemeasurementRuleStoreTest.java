package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementRuleStore store = RemeasurementRuleStores.newMemoryRemeasurementRuleStore();
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        store.save(item);
        RemeasurementRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
