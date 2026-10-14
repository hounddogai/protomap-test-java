package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceDigestVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StandalonePriceDigestVersionRangeRule rule = new StandalonePriceDigestVersionRangeRule(64, 120);
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("x", "y");
        item.setVersion(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
