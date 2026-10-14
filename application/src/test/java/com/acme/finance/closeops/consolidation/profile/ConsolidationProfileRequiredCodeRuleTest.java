package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationProfileRequiredCodeRule rule = new ConsolidationProfileRequiredCodeRule("consolidation profile needs an entry");
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
