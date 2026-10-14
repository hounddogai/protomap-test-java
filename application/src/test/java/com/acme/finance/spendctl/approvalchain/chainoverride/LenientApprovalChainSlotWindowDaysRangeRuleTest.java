package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientApprovalChainSlotWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        LenientApprovalChainSlotWindowDaysRangeRule rule = new LenientApprovalChainSlotWindowDaysRangeRule(32, 64);
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
