package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverOverrideRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CappedDriverOverrideRequiredEntityCodeRule rule = new CappedDriverOverrideRequiredEntityCodeRule("capped driver override needs a value");
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
