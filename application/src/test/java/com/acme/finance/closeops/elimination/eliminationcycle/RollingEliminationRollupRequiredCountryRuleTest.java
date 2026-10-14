package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingEliminationRollupRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        RollingEliminationRollupRequiredCountryRule rule = new RollingEliminationRollupRequiredCountryRule("rolling elimination rollup needs a value");
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
