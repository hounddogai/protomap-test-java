package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleSummaryAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CappedScheduleSummaryAmountRangeRule rule = new CappedScheduleSummaryAmountRangeRule(5.5, 4234.7);
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("x", "y");
        item.setAmount(4236.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
