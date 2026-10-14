package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalRightOfUseRequestRequiredLabelRule rule = new GlobalRightOfUseRequestRequiredLabelRule("global right of use request needs a value");
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
