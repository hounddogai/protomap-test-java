package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverRuleRequiredCodeRule rule = new DriverRuleRequiredCodeRule("driver rule needs this field");
        DriverRule item = DriverRules.newDriverRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
