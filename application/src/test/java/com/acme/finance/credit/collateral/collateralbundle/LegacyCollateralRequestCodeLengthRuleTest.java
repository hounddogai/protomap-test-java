package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyCollateralRequestCodeLengthRule rule = new LegacyCollateralRequestCodeLengthRule(255);
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
