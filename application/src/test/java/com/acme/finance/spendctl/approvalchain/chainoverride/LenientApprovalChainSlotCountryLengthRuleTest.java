package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientApprovalChainSlotCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        LenientApprovalChainSlotCountryLengthRule rule = new LenientApprovalChainSlotCountryLengthRule(1000);
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
