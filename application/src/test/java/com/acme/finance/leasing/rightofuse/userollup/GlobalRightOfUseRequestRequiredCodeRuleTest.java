package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalRightOfUseRequestRequiredCodeRule rule = new GlobalRightOfUseRequestRequiredCodeRule("global right of use request needs this field");
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
