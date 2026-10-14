package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        GlobalCapitalCallReservationCostRangeRule rule = new GlobalCapitalCallReservationCostRangeRule(2.4, 2501.0);
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("x", "y");
        item.setCost(2502.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
