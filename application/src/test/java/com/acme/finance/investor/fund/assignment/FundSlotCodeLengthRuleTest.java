package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundSlotCodeLengthRule rule = new FundSlotCodeLengthRule(64);
        FundSlot item = FundSlots.newFundSlot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
