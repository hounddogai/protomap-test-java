package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        WeightedRenewalAgreementDurationMinutesRangeRule rule = new WeightedRenewalAgreementDurationMinutesRangeRule(16, 86400);
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
