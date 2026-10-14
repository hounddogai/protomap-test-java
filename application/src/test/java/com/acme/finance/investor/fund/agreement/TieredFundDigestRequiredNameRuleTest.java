package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredFundDigestRequiredNameRule rule = new TieredFundDigestRequiredNameRule("tiered fund digest needs an entry");
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
