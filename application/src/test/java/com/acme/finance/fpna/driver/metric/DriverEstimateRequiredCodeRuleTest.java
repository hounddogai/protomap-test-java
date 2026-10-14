package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverEstimateRequiredCodeRule rule = new DriverEstimateRequiredCodeRule("driver estimate needs a value");
        DriverEstimate item = DriverEstimates.newDriverEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
