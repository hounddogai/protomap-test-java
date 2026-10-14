package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryRightOfUseOverrideRequiredEntityCodeRule rule = new PrimaryRightOfUseOverrideRequiredEntityCodeRule("primary right of use override needs a value");
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
