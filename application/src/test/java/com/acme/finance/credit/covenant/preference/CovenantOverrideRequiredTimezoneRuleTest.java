package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantOverrideRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CovenantOverrideRequiredTimezoneRule rule = new CovenantOverrideRequiredTimezoneRule("covenant override needs this field");
        CovenantOverride item = CovenantOverrides.newCovenantOverride("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
