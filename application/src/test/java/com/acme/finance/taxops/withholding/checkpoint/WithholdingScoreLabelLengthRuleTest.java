package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WithholdingScoreLabelLengthRule rule = new WithholdingScoreLabelLengthRule(32);
        WithholdingScore item = WithholdingScores.newWithholdingScore("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
