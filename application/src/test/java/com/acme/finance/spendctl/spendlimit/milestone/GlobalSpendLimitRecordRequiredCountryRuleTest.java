package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        GlobalSpendLimitRecordRequiredCountryRule rule = new GlobalSpendLimitRecordRequiredCountryRule("global spend limit record needs this field");
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
