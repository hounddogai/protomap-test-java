package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        TieredPoolAgreementThresholdRangeRule rule = new TieredPoolAgreementThresholdRangeRule(8.2, 1235.6);
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("x", "y");
        item.setThreshold(1237.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
