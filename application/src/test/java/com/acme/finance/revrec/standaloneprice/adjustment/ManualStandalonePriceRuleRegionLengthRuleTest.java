package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ManualStandalonePriceRuleRegionLengthRule rule = new ManualStandalonePriceRuleRegionLengthRule(86400);
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("x", "y");
        item.setRegion("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
