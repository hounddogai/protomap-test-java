package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRequestRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        DriverRequestRequiredFiscalPeriodRule rule = new DriverRequestRequiredFiscalPeriodRule("driver request needs an entry");
        DriverRequest item = DriverRequests.newDriverRequest("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
