package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLiquidityNoticeRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BatchedLiquidityNoticeRequiredChannelRule rule = new BatchedLiquidityNoticeRequiredChannelRule("batched liquidity notice needs a value");
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
