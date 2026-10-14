package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PrimaryEliminationCycleFxRateRangeRule rule = new PrimaryEliminationCycleFxRateRangeRule(3.7, 4952.0);
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("x", "y");
        item.setFxRate(4953.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
