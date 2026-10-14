package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnClaimInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        StatutoryReturnClaimInterestRateRangeRule rule = new StatutoryReturnClaimInterestRateRangeRule(1.5, 182.3);
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("x", "y");
        item.setInterestRate(183.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
