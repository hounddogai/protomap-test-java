package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationScoreCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        EliminationScoreCostCenterLengthRule rule = new EliminationScoreCostCenterLengthRule(3600);
        EliminationScore item = EliminationScores.newEliminationScore("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
