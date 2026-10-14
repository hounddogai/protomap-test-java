package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRenewalDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalRenewalDraftRequiredCodeRule rule = new RegionalRenewalDraftRequiredCodeRule("regional renewal draft needs this field");
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
