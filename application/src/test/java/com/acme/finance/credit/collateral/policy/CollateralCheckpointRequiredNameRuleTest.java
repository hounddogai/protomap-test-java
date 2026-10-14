package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CollateralCheckpointRequiredNameRule rule = new CollateralCheckpointRequiredNameRule("collateral checkpoint needs a value");
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
