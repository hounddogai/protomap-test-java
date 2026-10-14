package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFilingRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientFilingRuleRequiredCodeRule rule = new LenientFilingRuleRequiredCodeRule("lenient filing rule needs a value");
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
