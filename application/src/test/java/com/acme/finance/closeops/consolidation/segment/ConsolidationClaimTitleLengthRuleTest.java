package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ConsolidationClaimTitleLengthRule rule = new ConsolidationClaimTitleLengthRule(80);
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
