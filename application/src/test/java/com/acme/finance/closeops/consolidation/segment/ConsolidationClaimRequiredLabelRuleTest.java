package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ConsolidationClaimRequiredLabelRule rule = new ConsolidationClaimRequiredLabelRule("consolidation claim needs a value");
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
