package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        WeightedBillingSegmentBudgetRangeRule rule = new WeightedBillingSegmentBudgetRangeRule(8.4, 1566.9);
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("x", "y");
        item.setBudget(1568.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
