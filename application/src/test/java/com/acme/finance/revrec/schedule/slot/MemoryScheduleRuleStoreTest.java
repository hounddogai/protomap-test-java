package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleRuleStore store = ScheduleRuleStores.newMemoryScheduleRuleStore();
        ScheduleRule item = ScheduleRules.newScheduleRule("code-814", "title-36");
        store.save(item);
        ScheduleRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
