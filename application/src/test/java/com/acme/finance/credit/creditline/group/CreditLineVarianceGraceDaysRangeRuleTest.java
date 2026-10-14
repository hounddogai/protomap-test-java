package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineVarianceGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CreditLineVarianceGraceDaysRangeRule rule = new CreditLineVarianceGraceDaysRangeRule(120, 1000);
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
