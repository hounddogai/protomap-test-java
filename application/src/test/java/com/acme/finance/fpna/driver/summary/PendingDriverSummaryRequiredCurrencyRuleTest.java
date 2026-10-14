package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        PendingDriverSummaryRequiredCurrencyRule rule = new PendingDriverSummaryRequiredCurrencyRule("pending driver summary needs this field");
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
