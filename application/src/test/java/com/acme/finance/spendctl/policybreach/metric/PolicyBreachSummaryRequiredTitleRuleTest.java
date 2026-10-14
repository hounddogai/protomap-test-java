package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PolicyBreachSummaryRequiredTitleRule rule = new PolicyBreachSummaryRequiredTitleRule("policy breach summary needs this field");
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
