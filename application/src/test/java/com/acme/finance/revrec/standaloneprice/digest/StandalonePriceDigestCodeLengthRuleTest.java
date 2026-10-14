package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceDigestCodeLengthRule rule = new StandalonePriceDigestCodeLengthRule(32);
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
