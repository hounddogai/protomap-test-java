package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyCollateralRequestNameLengthRule rule = new LegacyCollateralRequestNameLengthRule(1000);
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
