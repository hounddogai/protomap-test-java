package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMappingTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CreditLineMappingTenorDaysRangeRule rule = new CreditLineMappingTenorDaysRangeRule(120, 1000);
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
