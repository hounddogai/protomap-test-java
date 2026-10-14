package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalDraftExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RegionalRenewalDraftExposureRangeRule rule = new RegionalRenewalDraftExposureRangeRule(1.3, 3349.7);
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("x", "y");
        item.setExposure(3351.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
