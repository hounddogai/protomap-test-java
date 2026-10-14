package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundDigestRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        TieredFundDigestRequiredDescriptionRule rule = new TieredFundDigestRequiredDescriptionRule("tiered fund digest needs an entry");
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
