package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationClaimValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ConsolidationClaimValueDateRangeRule rule = new ConsolidationClaimValueDateRangeRule(80, 120);
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
