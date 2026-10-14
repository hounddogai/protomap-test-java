package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LegacyFilingThresholdFloorValueRangeRule rule = new LegacyFilingThresholdFloorValueRangeRule(3.6, 4273.9);
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("x", "y");
        item.setFloorValue(4275.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
