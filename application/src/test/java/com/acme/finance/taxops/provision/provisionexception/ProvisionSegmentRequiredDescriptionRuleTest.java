package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionSegmentRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ProvisionSegmentRequiredDescriptionRule rule = new ProvisionSegmentRequiredDescriptionRule("provision segment needs this field");
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
