package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PrimaryDriverOverrideEntityCodeLengthRule rule = new PrimaryDriverOverrideEntityCodeLengthRule(120);
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
