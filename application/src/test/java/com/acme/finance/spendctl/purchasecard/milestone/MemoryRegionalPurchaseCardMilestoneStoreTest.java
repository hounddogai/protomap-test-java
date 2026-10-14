package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalPurchaseCardMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalPurchaseCardMilestoneStore store = RegionalPurchaseCardMilestoneStores.newMemoryRegionalPurchaseCardMilestoneStore();
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        store.save(item);
        RegionalPurchaseCardMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
