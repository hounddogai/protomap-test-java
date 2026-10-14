package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityNoticeRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        LiquidityNoticeRequiredCategoryRule rule = new LiquidityNoticeRequiredCategoryRule("liquidity notice needs an entry");
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
