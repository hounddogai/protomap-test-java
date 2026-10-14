package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationProfileCodeLengthRule rule = new ConsolidationProfileCodeLengthRule(1000);
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
