package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        DefaultTaxLotMappingBudgetRangeRule rule = new DefaultTaxLotMappingBudgetRangeRule(7.7, 2253.2);
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("x", "y");
        item.setBudget(2254.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
