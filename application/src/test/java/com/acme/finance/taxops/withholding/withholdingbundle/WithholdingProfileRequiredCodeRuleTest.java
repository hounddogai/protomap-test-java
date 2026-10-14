package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingProfileRequiredCodeRule rule = new WithholdingProfileRequiredCodeRule("withholding profile needs this field");
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
