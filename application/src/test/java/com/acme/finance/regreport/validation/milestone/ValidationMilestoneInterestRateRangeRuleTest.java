package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMilestoneInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ValidationMilestoneInterestRateRangeRule rule = new ValidationMilestoneInterestRateRangeRule(8.2, 1086.2);
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("x", "y");
        item.setInterestRate(1087.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
