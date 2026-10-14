package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyDistributionEstimateCodeLengthRule rule = new LegacyDistributionEstimateCodeLengthRule(32);
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
