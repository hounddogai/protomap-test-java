package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictWithholdingProfileInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        StrictWithholdingProfileInvoiceRefLengthRule rule = new StrictWithholdingProfileInvoiceRefLengthRule(3600);
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("x", "y");
        item.setInvoiceRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
