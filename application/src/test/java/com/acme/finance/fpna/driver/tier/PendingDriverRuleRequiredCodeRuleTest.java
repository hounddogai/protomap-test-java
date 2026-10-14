package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingDriverRuleRequiredCodeRule rule = new PendingDriverRuleRequiredCodeRule("pending driver rule needs a value");
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
