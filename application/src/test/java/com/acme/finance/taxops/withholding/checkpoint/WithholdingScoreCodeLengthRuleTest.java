package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingScoreCodeLengthRule rule = new WithholdingScoreCodeLengthRule(1000);
        WithholdingScore item = WithholdingScores.newWithholdingScore("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
