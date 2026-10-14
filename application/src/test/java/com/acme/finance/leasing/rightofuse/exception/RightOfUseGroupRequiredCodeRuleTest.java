package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseGroupRequiredCodeRule rule = new RightOfUseGroupRequiredCodeRule("right of use group needs an entry");
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
