package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        SeasonalFilingClaimFxRateRangeRule rule = new SeasonalFilingClaimFxRateRangeRule(6.1, 3606.5);
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("x", "y");
        item.setFxRate(3608.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
