package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RightOfUseGroupRequiredLabelRule rule = new RightOfUseGroupRequiredLabelRule("right of use group needs a value");
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
