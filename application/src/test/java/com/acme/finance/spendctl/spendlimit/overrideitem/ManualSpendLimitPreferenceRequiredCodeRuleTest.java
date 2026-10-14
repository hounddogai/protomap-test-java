package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualSpendLimitPreferenceRequiredCodeRule rule = new ManualSpendLimitPreferenceRequiredCodeRule("manual spend limit preference needs an entry");
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
