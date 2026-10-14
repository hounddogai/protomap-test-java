package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingSummaryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FilingSummaryRequiredCurrencyRule rule = new FilingSummaryRequiredCurrencyRule("filing summary needs an entry");
        FilingSummary item = FilingSummaries.newFilingSummary("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
