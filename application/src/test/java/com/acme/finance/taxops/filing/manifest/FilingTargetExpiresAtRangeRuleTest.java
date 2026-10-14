package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTargetExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        FilingTargetExpiresAtRangeRule rule = new FilingTargetExpiresAtRangeRule(16, 1000);
        FilingTarget item = FilingTargets.newFilingTarget("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
