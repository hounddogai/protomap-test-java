package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquidityGroupRequiredTitleRule rule = new LiquidityGroupRequiredTitleRule("liquidity group needs this field");
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
