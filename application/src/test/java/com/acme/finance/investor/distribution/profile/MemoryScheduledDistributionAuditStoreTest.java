package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledDistributionAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledDistributionAuditStore store = ScheduledDistributionAuditStores.newMemoryScheduledDistributionAuditStore();
        ScheduledDistributionAudit item = ScheduledDistributionAudits.newScheduledDistributionAudit("code-360", "label-995");
        store.save(item);
        ScheduledDistributionAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
