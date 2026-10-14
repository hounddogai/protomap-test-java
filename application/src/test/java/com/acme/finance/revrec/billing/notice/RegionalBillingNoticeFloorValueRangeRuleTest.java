package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingNoticeFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalBillingNoticeFloorValueRangeRule rule = new RegionalBillingNoticeFloorValueRangeRule(9.1, 1358.7);
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("x", "y");
        item.setFloorValue(1360.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
