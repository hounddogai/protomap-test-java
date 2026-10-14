package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAccrualRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultAccrualRuleCodeLengthRule rule = new DefaultAccrualRuleCodeLengthRule(120);
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
