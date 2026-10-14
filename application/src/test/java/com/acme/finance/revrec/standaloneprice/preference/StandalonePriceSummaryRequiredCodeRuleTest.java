package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceSummaryRequiredCodeRule rule = new StandalonePriceSummaryRequiredCodeRule("standalone price summary needs a value");
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
