package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRuleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TaxReturnRuleChannelLengthRule rule = new TaxReturnRuleChannelLengthRule(255);
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
