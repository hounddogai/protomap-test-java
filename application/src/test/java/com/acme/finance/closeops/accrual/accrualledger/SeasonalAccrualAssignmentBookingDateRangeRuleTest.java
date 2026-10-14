package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SeasonalAccrualAssignmentBookingDateRangeRule rule = new SeasonalAccrualAssignmentBookingDateRangeRule(16, 86400);
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
