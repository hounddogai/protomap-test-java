package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ManualLimitBreachGroupRequiredOwnerIdRule rule = new ManualLimitBreachGroupRequiredOwnerIdRule("manual limit breach group needs this field");
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
