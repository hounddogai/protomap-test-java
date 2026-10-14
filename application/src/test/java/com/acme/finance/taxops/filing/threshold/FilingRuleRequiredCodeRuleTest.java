package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingRuleRequiredCodeRule rule = new FilingRuleRequiredCodeRule("filing rule needs this field");
        FilingRule item = FilingRules.newFilingRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
