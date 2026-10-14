package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        EliminationThresholdRequiredNameRule rule = new EliminationThresholdRequiredNameRule("elimination threshold needs a value");
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
