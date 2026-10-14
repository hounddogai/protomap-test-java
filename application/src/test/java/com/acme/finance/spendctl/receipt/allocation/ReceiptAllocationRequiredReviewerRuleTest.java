package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptAllocationRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ReceiptAllocationRequiredReviewerRule rule = new ReceiptAllocationRequiredReviewerRule("receipt allocation needs an entry");
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
