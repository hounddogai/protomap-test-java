package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanRecordBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        HeadcountPlanRecordBudgetRangeRule rule = new HeadcountPlanRecordBudgetRangeRule(7.2, 215.6);
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("x", "y");
        item.setBudget(217.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
