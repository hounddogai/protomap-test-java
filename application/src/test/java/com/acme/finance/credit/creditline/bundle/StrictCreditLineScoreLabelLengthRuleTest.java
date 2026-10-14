package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCreditLineScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictCreditLineScoreLabelLengthRule rule = new StrictCreditLineScoreLabelLengthRule(3600);
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
