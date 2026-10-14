package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictLiquidityNoticeRequiredNameRule rule = new StrictLiquidityNoticeRequiredNameRule("strict liquidity notice needs this field");
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
