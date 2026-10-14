package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallScoreCodeLengthRule rule = new CapitalCallScoreCodeLengthRule(120);
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
