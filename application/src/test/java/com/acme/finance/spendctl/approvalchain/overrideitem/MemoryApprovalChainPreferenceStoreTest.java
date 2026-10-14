package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainPreferenceStore store = ApprovalChainPreferenceStores.newMemoryApprovalChainPreferenceStore();
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("code-606", "name-127");
        store.save(item);
        ApprovalChainPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
