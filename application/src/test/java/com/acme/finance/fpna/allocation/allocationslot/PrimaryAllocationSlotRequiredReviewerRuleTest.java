package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationSlotRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PrimaryAllocationSlotRequiredReviewerRule rule = new PrimaryAllocationSlotRequiredReviewerRule("primary allocation slot needs this field");
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
