package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RegionalRightOfUseMappingBudgetRangeRule rule = new RegionalRightOfUseMappingBudgetRangeRule(5.7, 1753.3);
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("x", "y");
        item.setBudget(1754.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
