package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingEliminationRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingEliminationRollupRequiredNameRule rule = new RollingEliminationRollupRequiredNameRule("rolling elimination rollup needs this field");
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
