package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientTemplateScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientTemplateScheduleStore store = LenientTemplateScheduleStores.newMemoryLenientTemplateScheduleStore();
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("code-907", "title-125");
        store.save(item);
        LenientTemplateSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
