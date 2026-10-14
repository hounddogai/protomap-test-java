package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DriverEstimateCodeLengthRule rule = new DriverEstimateCodeLengthRule(32);
        DriverEstimate item = DriverEstimates.newDriverEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
