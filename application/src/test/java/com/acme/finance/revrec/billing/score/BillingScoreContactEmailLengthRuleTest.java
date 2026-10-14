package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingScoreContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        BillingScoreContactEmailLengthRule rule = new BillingScoreContactEmailLengthRule(86400);
        BillingScore item = BillingScores.newBillingScore("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
