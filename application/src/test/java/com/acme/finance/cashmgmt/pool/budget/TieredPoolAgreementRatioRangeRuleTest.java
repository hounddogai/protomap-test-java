package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        TieredPoolAgreementRatioRangeRule rule = new TieredPoolAgreementRatioRangeRule(3.4, 4249.2);
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("x", "y");
        item.setRatio(4250.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
