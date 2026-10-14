package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioNoticeStore store = ScenarioNoticeStores.newMemoryScenarioNoticeStore();
        ScenarioNotice item = ScenarioNotices.newScenarioNotice("code-708", "label-375");
        store.save(item);
        ScenarioNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
