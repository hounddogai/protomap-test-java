package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RollingStatutoryReturnThresholdRequiredCostCenterRule rule = new RollingStatutoryReturnThresholdRequiredCostCenterRule(
                "rolling statutory return threshold needs this field");
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
