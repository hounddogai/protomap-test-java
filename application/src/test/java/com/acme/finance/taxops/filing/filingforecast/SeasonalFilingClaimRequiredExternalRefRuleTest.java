package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        SeasonalFilingClaimRequiredExternalRefRule rule = new SeasonalFilingClaimRequiredExternalRefRule("seasonal filing claim needs this field");
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
