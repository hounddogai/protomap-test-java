package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DriverQuotaRequiredTitleRule rule = new DriverQuotaRequiredTitleRule("driver quota needs this field");
        DriverQuota item = DriverQuotas.newDriverQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
