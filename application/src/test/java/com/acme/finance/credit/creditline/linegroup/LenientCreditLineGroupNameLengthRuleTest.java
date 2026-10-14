package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCreditLineGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientCreditLineGroupNameLengthRule rule = new LenientCreditLineGroupNameLengthRule(16);
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
