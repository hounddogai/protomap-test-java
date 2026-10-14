package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineVarianceTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CreditLineVarianceTenorDaysRangeRule rule = new CreditLineVarianceTenorDaysRangeRule(80, 255);
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
