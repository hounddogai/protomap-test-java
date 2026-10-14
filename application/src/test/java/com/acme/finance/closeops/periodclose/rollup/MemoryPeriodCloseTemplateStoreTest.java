package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseTemplateStore store = PeriodCloseTemplateStores.newMemoryPeriodCloseTemplateStore();
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        store.save(item);
        PeriodCloseTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
