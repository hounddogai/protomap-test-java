package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineRuleRequiredCodeRule rule = new CreditLineRuleRequiredCodeRule("credit line rule needs a value");
        CreditLineRule item = CreditLineRules.newCreditLineRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
