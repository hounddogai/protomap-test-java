package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDraftCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PrimaryBillingDraftCeilingRangeRule rule = new PrimaryBillingDraftCeilingRangeRule(2.7, 3370.0);
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("x", "y");
        item.setCeiling(3371.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
