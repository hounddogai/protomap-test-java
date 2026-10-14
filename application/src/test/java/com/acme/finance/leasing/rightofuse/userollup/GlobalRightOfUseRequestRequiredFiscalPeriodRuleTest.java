package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        GlobalRightOfUseRequestRequiredFiscalPeriodRule rule = new GlobalRightOfUseRequestRequiredFiscalPeriodRule("global right of use request needs this field");
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
