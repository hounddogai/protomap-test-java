package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        FilingNoticeCostRangeRule rule = new FilingNoticeCostRangeRule(1.7, 442.2);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setCost(443.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
