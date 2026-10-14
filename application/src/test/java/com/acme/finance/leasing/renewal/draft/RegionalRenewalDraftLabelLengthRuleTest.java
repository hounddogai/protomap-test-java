package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRenewalDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalRenewalDraftLabelLengthRule rule = new RegionalRenewalDraftLabelLengthRule(80);
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
