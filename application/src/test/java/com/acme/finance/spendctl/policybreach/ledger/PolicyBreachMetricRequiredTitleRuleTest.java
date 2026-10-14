package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PolicyBreachMetricRequiredTitleRule rule = new PolicyBreachMetricRequiredTitleRule("policy breach metric needs this field");
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
