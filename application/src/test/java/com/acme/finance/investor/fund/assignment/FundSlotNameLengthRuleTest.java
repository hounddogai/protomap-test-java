package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FundSlotNameLengthRule rule = new FundSlotNameLengthRule(120);
        FundSlot item = FundSlots.newFundSlot("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
