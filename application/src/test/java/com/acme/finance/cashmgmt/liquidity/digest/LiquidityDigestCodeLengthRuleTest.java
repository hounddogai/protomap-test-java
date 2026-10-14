package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquidityDigestCodeLengthRule rule = new LiquidityDigestCodeLengthRule(80);
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
