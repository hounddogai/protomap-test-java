package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualLimitBreachGroupRequiredCodeRule rule = new ManualLimitBreachGroupRequiredCodeRule("manual limit breach group needs an entry");
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
