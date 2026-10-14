package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralReservationApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        DeferralReservationApprovalLimitRangeRule rule = new DeferralReservationApprovalLimitRangeRule(5.3, 4650.2);
        DeferralReservation item = DeferralReservations.newDeferralReservation("x", "y");
        item.setApprovalLimit(4651.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
