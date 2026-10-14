package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCommitmentAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCommitmentAuditStore store = DefaultCommitmentAuditStores.newMemoryDefaultCommitmentAuditStore();
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("code-836", "name-222");
        store.save(item);
        DefaultCommitmentAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
