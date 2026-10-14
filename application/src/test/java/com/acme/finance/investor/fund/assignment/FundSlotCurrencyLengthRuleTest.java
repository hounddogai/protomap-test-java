package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundSlotCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        FundSlotCurrencyLengthRule rule = new FundSlotCurrencyLengthRule(1000);
        FundSlot item = FundSlots.newFundSlot("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
