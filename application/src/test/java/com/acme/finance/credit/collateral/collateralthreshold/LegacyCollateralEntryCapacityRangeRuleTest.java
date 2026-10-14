package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralEntryCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LegacyCollateralEntryCapacityRangeRule rule = new LegacyCollateralEntryCapacityRangeRule(16, 255);
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
