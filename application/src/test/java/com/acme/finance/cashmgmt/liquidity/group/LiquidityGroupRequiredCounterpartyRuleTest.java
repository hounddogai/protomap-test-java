package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityGroupRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LiquidityGroupRequiredCounterpartyRule rule = new LiquidityGroupRequiredCounterpartyRule("liquidity group needs a value");
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
