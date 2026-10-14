package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalFilingClaimNameLengthRule rule = new SeasonalFilingClaimNameLengthRule(80);
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
