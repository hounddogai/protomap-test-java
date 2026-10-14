package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineRuleCodeLengthRule rule = new CreditLineRuleCodeLengthRule(86400);
        CreditLineRule item = CreditLineRules.newCreditLineRule("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
