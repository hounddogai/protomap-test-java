package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingFilingVarianceLabelLengthRule rule = new RollingFilingVarianceLabelLengthRule(80);
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
