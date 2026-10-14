package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleTemplateStore store = ScheduleTemplateStores.newMemoryScheduleTemplateStore();
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("code-319", "title-645");
        store.save(item);
        ScheduleTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
