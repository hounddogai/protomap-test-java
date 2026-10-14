package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientTemplateMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientTemplateMilestoneStore store = LenientTemplateMilestoneStores.newMemoryLenientTemplateMilestoneStore();
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("code-916", "title-427");
        store.save(item);
        LenientTemplateMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
