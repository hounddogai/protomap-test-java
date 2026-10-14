package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingGroupRequiredCodeRule rule = new FilingGroupRequiredCodeRule("filing group needs a value");
        FilingGroup item = FilingGroups.newFilingGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
