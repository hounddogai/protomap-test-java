package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LegacyCollateralRequestVersionRangeRule rule = new LegacyCollateralRequestVersionRangeRule(120, 86400);
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
