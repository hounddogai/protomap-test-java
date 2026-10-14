package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingSummaryRequiredNameRule rule = new FilingSummaryRequiredNameRule("filing summary needs an entry");
        FilingSummary item = FilingSummaries.newFilingSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
