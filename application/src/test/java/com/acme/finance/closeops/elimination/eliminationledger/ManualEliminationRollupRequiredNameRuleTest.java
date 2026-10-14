package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualEliminationRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualEliminationRollupRequiredNameRule rule = new ManualEliminationRollupRequiredNameRule("manual elimination rollup needs this field");
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
