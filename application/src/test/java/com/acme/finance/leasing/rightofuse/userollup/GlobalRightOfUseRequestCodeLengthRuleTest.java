package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalRightOfUseRequestCodeLengthRule rule = new GlobalRightOfUseRequestCodeLengthRule(16);
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
