package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingDraftCodeLengthRule rule = new WithholdingDraftCodeLengthRule(16);
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
