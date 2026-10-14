package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepVariancePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        SweepVariancePrincipalRangeRule rule = new SweepVariancePrincipalRangeRule(9.4, 3154.0);
        SweepVariance item = SweepVariances.newSweepVariance("x", "y");
        item.setPrincipal(3155.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
