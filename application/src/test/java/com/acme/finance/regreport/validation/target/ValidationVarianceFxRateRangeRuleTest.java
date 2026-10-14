package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationVarianceFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ValidationVarianceFxRateRangeRule rule = new ValidationVarianceFxRateRangeRule(3.8, 2936.8);
        ValidationVariance item = ValidationVariances.newValidationVariance("x", "y");
        item.setFxRate(2938.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
