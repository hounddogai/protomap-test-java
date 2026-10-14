package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCollateralEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyCollateralEntryLabelLengthRule rule = new LegacyCollateralEntryLabelLengthRule(86400);
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
