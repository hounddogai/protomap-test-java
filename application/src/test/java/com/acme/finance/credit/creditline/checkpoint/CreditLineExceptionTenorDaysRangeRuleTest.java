package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineExceptionTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CreditLineExceptionTenorDaysRangeRule rule = new CreditLineExceptionTenorDaysRangeRule(1000, 1000);
        CreditLineException item = CreditLineExceptions.newCreditLineException("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
