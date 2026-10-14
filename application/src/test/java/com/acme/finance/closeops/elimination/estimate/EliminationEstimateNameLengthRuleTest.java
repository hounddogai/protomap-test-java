package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        EliminationEstimateNameLengthRule rule = new EliminationEstimateNameLengthRule(32);
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
