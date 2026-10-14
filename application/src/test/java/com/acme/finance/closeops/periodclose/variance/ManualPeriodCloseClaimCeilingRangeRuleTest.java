package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ManualPeriodCloseClaimCeilingRangeRule rule = new ManualPeriodCloseClaimCeilingRangeRule(5.7, 1485.8);
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("x", "y");
        item.setCeiling(1487.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
