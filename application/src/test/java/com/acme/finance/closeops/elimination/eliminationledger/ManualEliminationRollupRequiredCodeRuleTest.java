package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualEliminationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualEliminationRollupRequiredCodeRule rule = new ManualEliminationRollupRequiredCodeRule("manual elimination rollup needs this field");
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
