package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverBaselineRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        TieredDriverBaselineRequiredSummaryRule rule = new TieredDriverBaselineRequiredSummaryRule("tiered driver baseline needs this field");
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
