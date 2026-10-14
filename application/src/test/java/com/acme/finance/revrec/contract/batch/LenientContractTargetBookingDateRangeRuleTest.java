package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractTargetBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        LenientContractTargetBookingDateRangeRule rule = new LenientContractTargetBookingDateRangeRule(32, 64);
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
