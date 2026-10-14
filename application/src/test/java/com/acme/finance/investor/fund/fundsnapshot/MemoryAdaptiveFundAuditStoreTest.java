package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveFundAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveFundAuditStore store = AdaptiveFundAuditStores.newMemoryAdaptiveFundAuditStore();
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("code-276", "name-241");
        store.save(item);
        AdaptiveFundAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
