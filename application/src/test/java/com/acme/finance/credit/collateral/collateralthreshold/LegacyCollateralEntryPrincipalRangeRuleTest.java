package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralEntryPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        LegacyCollateralEntryPrincipalRangeRule rule = new LegacyCollateralEntryPrincipalRangeRule(1.1, 1068.2);
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("x", "y");
        item.setPrincipal(1069.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
