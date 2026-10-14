package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCreditLineGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualCreditLineGroupNameLengthRule rule = new ManualCreditLineGroupNameLengthRule(3600);
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
