package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CappedAllocationDraftRequiredPhoneRule rule = new CappedAllocationDraftRequiredPhoneRule("capped allocation draft needs a value");
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
