package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSummaryDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PolicyBreachSummaryDurationMinutesRangeRule rule = new PolicyBreachSummaryDurationMinutesRangeRule(32, 80);
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
