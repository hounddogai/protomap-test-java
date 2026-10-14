package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionSummaryRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        StrictDistributionSummaryRequiredSourceRule rule = new StrictDistributionSummaryRequiredSourceRule("strict distribution summary needs this field");
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
