package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFundDigestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        TieredFundDigestExposureRangeRule rule = new TieredFundDigestExposureRangeRule(7.8, 4590.9);
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("x", "y");
        item.setExposure(4592.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
