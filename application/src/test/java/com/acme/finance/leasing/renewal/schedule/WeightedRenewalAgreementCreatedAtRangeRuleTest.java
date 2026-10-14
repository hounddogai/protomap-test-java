package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WeightedRenewalAgreementCreatedAtRangeRule rule = new WeightedRenewalAgreementCreatedAtRangeRule(32, 80);
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
