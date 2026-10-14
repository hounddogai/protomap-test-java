package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalDraftFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalRenewalDraftFloorValueRangeRule rule = new RegionalRenewalDraftFloorValueRangeRule(3.7, 2107.0);
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("x", "y");
        item.setFloorValue(2108.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
