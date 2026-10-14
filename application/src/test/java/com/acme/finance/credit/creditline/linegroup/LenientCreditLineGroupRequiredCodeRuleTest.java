package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCreditLineGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientCreditLineGroupRequiredCodeRule rule = new LenientCreditLineGroupRequiredCodeRule("lenient credit line group needs this field");
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
