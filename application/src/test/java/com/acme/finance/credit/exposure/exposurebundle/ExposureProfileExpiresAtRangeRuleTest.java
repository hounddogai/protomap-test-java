package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureProfileExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ExposureProfileExpiresAtRangeRule rule = new ExposureProfileExpiresAtRangeRule(64, 80);
        ExposureProfile item = ExposureProfiles.newExposureProfile("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
