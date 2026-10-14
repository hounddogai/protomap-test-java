package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantCheckpointRequiredCodeRule rule = new CovenantCheckpointRequiredCodeRule("covenant checkpoint needs this field");
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
