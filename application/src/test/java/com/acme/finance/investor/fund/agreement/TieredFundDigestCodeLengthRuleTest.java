package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredFundDigestCodeLengthRule rule = new TieredFundDigestCodeLengthRule(64);
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
