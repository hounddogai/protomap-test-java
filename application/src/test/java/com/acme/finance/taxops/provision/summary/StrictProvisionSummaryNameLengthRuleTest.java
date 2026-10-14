package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictProvisionSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictProvisionSummaryNameLengthRule rule = new StrictProvisionSummaryNameLengthRule(86400);
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
