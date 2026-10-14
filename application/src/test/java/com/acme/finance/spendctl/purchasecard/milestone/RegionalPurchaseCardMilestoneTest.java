package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneTest {
    @Test
    void startsInOpen() {
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        assertEquals(RegionalPurchaseCardMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        try {
            item.moveTo(RegionalPurchaseCardMilestoneStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalPurchaseCardMilestoneStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        item.setStatus(RegionalPurchaseCardMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalPurchaseCardMilestoneStatus.OPEN), "move");
    }
}
