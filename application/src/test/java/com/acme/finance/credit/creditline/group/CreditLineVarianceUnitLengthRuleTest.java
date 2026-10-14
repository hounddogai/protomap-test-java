package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineVarianceUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        CreditLineVarianceUnitLengthRule rule = new CreditLineVarianceUnitLengthRule(80);
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
