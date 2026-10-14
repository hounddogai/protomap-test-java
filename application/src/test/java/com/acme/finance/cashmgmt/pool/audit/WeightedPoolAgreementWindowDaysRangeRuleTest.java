package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPoolAgreementWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        WeightedPoolAgreementWindowDaysRangeRule rule = new WeightedPoolAgreementWindowDaysRangeRule(16, 120);
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
