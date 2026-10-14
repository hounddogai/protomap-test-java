package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationProfileRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        ConsolidationProfileRequiredGlAccountRule rule = new ConsolidationProfileRequiredGlAccountRule("consolidation profile needs this field");
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
