package com.acme.finance.closeops.accrual.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAccrualScoreNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedAccrualScoreNameLengthRule rule = new WeightedAccrualScoreNameLengthRule(64);
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
