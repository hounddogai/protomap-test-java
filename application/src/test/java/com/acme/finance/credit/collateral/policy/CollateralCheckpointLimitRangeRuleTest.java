package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralCheckpointLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CollateralCheckpointLimitRangeRule rule = new CollateralCheckpointLimitRangeRule(3600, 86400);
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
