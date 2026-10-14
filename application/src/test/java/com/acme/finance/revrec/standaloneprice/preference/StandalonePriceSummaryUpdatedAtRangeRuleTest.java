package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSummaryUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StandalonePriceSummaryUpdatedAtRangeRule rule = new StandalonePriceSummaryUpdatedAtRangeRule(80, 86400);
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
