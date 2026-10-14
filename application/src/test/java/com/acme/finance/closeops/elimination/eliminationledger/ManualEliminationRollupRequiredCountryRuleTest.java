package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualEliminationRollupRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ManualEliminationRollupRequiredCountryRule rule = new ManualEliminationRollupRequiredCountryRule("manual elimination rollup needs this field");
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
