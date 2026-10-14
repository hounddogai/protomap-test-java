package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingDraftRequiredCodeRule rule = new WithholdingDraftRequiredCodeRule("withholding draft needs an entry");
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
