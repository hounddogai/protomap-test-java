package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDraftRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        WithholdingDraftRequiredChecksumRule rule = new WithholdingDraftRequiredChecksumRule("withholding draft needs a value");
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
