package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationTierMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        EliminationTierMaximumRangeRule rule = new EliminationTierMaximumRangeRule(5.9, 1393.0);
        EliminationTier item = EliminationTiers.newEliminationTier("x", "y");
        item.setMaximum(1394.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
