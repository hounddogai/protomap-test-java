package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientApprovalChainSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientApprovalChainSlotStore store = LenientApprovalChainSlotStores.newMemoryLenientApprovalChainSlotStore();
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("code-529", "label-841");
        store.save(item);
        LenientApprovalChainSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
