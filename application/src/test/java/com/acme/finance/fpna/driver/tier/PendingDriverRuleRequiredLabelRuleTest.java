package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingDriverRuleRequiredLabelRule rule = new PendingDriverRuleRequiredLabelRule("pending driver rule needs this field");
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
