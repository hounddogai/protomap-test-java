package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAdjustmentLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RatingAdjustmentLedgerCodeLengthRule rule = new RatingAdjustmentLedgerCodeLengthRule(64);
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
