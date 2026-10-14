package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineVarianceRequiredCodeRule rule = new CreditLineVarianceRequiredCodeRule("credit line variance needs this field");
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
