package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityNoticeRequiredCodeRule rule = new LiquidityNoticeRequiredCodeRule("liquidity notice needs a value");
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
