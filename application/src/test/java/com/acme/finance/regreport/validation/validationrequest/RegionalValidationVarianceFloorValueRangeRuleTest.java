package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalValidationVarianceFloorValueRangeRule rule = new RegionalValidationVarianceFloorValueRangeRule(0.5, 4919.0);
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("x", "y");
        item.setFloorValue(4920.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
