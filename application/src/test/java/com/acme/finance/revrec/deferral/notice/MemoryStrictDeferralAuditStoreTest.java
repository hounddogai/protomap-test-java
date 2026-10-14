package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictDeferralAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictDeferralAuditStore store = StrictDeferralAuditStores.newMemoryStrictDeferralAuditStore();
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("code-614", "label-496");
        store.save(item);
        StrictDeferralAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
