package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineVarianceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CreditLineVarianceRequiredNameRule rule = new CreditLineVarianceRequiredNameRule("credit line variance needs a value");
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
