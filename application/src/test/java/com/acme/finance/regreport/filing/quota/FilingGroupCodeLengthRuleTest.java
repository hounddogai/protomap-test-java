package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingGroupCodeLengthRule rule = new FilingGroupCodeLengthRule(120);
        FilingGroup item = FilingGroups.newFilingGroup("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
