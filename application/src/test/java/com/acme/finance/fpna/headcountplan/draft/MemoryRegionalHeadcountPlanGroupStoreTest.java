package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalHeadcountPlanGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalHeadcountPlanGroupStore store = RegionalHeadcountPlanGroupStores.newMemoryRegionalHeadcountPlanGroupStore();
        RegionalHeadcountPlanGroup item = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup("code-866", "title-194");
        store.save(item);
        RegionalHeadcountPlanGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
