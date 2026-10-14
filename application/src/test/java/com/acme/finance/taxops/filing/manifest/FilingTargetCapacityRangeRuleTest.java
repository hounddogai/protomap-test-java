package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTargetCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FilingTargetCapacityRangeRule rule = new FilingTargetCapacityRangeRule(80, 86400);
        FilingTarget item = FilingTargets.newFilingTarget("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
