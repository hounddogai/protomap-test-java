package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRenewalCycleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LegacyRenewalCycleVersionRangeRule rule = new LegacyRenewalCycleVersionRangeRule(64, 64);
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("x", "y");
        item.setVersion(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
