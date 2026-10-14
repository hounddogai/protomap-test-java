package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualScheduleRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualScheduleRuleStore store = ManualScheduleRuleStores.newMemoryManualScheduleRuleStore();
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        store.save(item);
        ManualScheduleRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
