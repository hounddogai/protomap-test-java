package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralNoticePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        CollateralNoticePriorityRangeRule rule = new CollateralNoticePriorityRangeRule(32, 1000);
        CollateralNotice item = CollateralNotices.newCollateralNotice("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
