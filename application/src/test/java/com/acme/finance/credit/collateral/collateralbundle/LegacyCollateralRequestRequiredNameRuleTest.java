package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyCollateralRequestRequiredNameRule rule = new LegacyCollateralRequestRequiredNameRule("legacy collateral request needs an entry");
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
