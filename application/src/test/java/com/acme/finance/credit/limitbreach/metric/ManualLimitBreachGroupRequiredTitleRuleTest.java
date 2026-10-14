package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualLimitBreachGroupRequiredTitleRule rule = new ManualLimitBreachGroupRequiredTitleRule("manual limit breach group needs a value");
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
