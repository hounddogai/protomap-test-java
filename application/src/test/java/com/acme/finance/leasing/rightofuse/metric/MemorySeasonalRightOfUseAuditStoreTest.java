package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalRightOfUseAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalRightOfUseAuditStore store = SeasonalRightOfUseAuditStores.newMemorySeasonalRightOfUseAuditStore();
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("code-807", "label-623");
        store.save(item);
        SeasonalRightOfUseAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
