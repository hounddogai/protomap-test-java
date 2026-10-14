package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationClaimRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ConsolidationClaimRequiredChannelRule rule = new ConsolidationClaimRequiredChannelRule("consolidation claim needs a value");
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
