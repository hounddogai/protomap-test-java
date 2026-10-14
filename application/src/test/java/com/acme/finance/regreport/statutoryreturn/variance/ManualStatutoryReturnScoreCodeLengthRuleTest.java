package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualStatutoryReturnScoreCodeLengthRule rule = new ManualStatutoryReturnScoreCodeLengthRule(86400);
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
