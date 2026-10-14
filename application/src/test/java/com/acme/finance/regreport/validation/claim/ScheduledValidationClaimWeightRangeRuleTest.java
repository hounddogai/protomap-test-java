package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationClaimWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ScheduledValidationClaimWeightRangeRule rule = new ScheduledValidationClaimWeightRangeRule(0.8, 1957.5);
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("x", "y");
        item.setWeight(1959.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
