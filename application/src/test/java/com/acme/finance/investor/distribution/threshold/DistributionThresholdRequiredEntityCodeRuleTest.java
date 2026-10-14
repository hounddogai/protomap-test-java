package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionThresholdRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        DistributionThresholdRequiredEntityCodeRule rule = new DistributionThresholdRequiredEntityCodeRule("distribution threshold needs this field");
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
