package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingScenarioNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingScenarioNoticeStore store = RollingScenarioNoticeStores.newMemoryRollingScenarioNoticeStore();
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        store.save(item);
        RollingScenarioNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
