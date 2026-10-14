package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureTargetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ExposureTargetRevisionRangeRule rule = new ExposureTargetRevisionRangeRule(255, 86400);
        ExposureTarget item = ExposureTargets.newExposureTarget("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
