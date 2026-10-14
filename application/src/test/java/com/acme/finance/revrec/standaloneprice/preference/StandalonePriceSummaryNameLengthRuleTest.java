package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePriceSummaryNameLengthRule rule = new StandalonePriceSummaryNameLengthRule(86400);
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
