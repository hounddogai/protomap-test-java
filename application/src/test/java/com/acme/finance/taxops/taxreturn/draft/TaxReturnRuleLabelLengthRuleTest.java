package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxReturnRuleLabelLengthRule rule = new TaxReturnRuleLabelLengthRule(86400);
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
