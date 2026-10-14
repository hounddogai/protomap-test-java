package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualSpendLimitPreferenceRequiredTitleRule rule = new ManualSpendLimitPreferenceRequiredTitleRule("manual spend limit preference needs an entry");
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
