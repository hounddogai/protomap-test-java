package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralCheckpointCodeLengthRule rule = new CollateralCheckpointCodeLengthRule(1000);
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
