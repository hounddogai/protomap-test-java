package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRollupRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CovenantRollupRequiredPhoneRule rule = new CovenantRollupRequiredPhoneRule("covenant rollup needs this field");
        CovenantRollup item = CovenantRollups.newCovenantRollup("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
