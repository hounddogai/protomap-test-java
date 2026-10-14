package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        GlobalRightOfUseRequestLocaleLengthRule rule = new GlobalRightOfUseRequestLocaleLengthRule(16);
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
