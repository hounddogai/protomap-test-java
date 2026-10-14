package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundDigestDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TieredFundDigestDescriptionLengthRule rule = new TieredFundDigestDescriptionLengthRule(3600);
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
