package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingTargetNameLengthRule rule = new FilingTargetNameLengthRule(120);
        FilingTarget item = FilingTargets.newFilingTarget("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
