package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMappingInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CreditLineMappingInterestRateRangeRule rule = new CreditLineMappingInterestRateRangeRule(2.5, 3218.4);
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("x", "y");
        item.setInterestRate(3219.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
