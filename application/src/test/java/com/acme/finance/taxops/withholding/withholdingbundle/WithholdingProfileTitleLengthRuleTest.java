package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WithholdingProfileTitleLengthRule rule = new WithholdingProfileTitleLengthRule(86400);
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
