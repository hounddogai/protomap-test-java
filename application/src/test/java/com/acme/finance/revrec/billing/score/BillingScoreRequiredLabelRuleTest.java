package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingScoreRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BillingScoreRequiredLabelRule rule = new BillingScoreRequiredLabelRule("billing score needs a value");
        BillingScore item = BillingScores.newBillingScore("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
