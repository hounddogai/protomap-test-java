package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalFilingClaimRequiredCodeRule rule = new SeasonalFilingClaimRequiredCodeRule("seasonal filing claim needs an entry");
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
