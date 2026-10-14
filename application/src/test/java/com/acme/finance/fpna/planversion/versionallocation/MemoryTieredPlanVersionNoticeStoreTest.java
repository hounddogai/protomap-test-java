package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPlanVersionNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPlanVersionNoticeStore store = TieredPlanVersionNoticeStores.newMemoryTieredPlanVersionNoticeStore();
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        store.save(item);
        TieredPlanVersionNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
