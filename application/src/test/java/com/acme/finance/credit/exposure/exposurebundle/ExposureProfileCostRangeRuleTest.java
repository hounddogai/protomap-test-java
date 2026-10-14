package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureProfileCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ExposureProfileCostRangeRule rule = new ExposureProfileCostRangeRule(7.0, 3192.5);
        ExposureProfile item = ExposureProfiles.newExposureProfile("x", "y");
        item.setCost(3194.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
