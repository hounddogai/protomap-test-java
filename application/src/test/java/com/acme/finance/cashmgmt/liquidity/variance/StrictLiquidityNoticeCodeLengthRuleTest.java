package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictLiquidityNoticeCodeLengthRule rule = new StrictLiquidityNoticeCodeLengthRule(86400);
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
