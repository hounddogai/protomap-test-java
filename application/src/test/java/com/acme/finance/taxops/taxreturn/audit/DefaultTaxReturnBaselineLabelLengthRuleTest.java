package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnBaselineLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultTaxReturnBaselineLabelLengthRule rule = new DefaultTaxReturnBaselineLabelLengthRule(32);
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
