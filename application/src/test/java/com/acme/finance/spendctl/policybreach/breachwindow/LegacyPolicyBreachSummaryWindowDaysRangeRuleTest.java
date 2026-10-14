package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachSummaryWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        LegacyPolicyBreachSummaryWindowDaysRangeRule rule = new LegacyPolicyBreachSummaryWindowDaysRangeRule(64, 120);
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
