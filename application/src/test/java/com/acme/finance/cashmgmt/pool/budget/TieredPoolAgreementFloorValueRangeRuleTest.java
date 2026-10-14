package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        TieredPoolAgreementFloorValueRangeRule rule = new TieredPoolAgreementFloorValueRangeRule(2.8, 1184.6);
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("x", "y");
        item.setFloorValue(1186.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
