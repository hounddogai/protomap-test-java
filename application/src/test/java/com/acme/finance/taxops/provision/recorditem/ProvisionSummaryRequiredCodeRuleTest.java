package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionSummaryRequiredCodeRule rule = new ProvisionSummaryRequiredCodeRule("provision summary needs an entry");
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
