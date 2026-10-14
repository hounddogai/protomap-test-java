package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        BatchedTaxReturnGroupCostRangeRule rule = new BatchedTaxReturnGroupCostRangeRule(1.9, 1503.0);
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("x", "y");
        item.setCost(1504.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
