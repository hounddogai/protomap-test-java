package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingRequestRequiredNameRule rule = new WithholdingRequestRequiredNameRule("withholding request needs this field");
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
