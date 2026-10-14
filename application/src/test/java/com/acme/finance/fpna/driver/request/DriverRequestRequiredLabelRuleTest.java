package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DriverRequestRequiredLabelRule rule = new DriverRequestRequiredLabelRule("driver request needs an entry");
        DriverRequest item = DriverRequests.newDriverRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
