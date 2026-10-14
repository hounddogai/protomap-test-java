package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverEstimateRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        DriverEstimateRequiredFiscalPeriodRule rule = new DriverEstimateRequiredFiscalPeriodRule("driver estimate needs this field");
        DriverEstimate item = DriverEstimates.newDriverEstimate("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
