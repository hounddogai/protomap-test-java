package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyPolicyBreachSummaryRequiredCodeRule rule = new LegacyPolicyBreachSummaryRequiredCodeRule("legacy policy breach summary needs this field");
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
