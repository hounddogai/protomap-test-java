package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CashPositionAssignmentInterestRateRangeRule rule = new CashPositionAssignmentInterestRateRangeRule(7.7, 1148.6);
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("x", "y");
        item.setInterestRate(1150.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
