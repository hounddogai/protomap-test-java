package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledApprovalChainOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledApprovalChainOverrideStore store = ScheduledApprovalChainOverrideStores.newMemoryScheduledApprovalChainOverrideStore();
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("code-251", "label-596");
        store.save(item);
        ScheduledApprovalChainOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
