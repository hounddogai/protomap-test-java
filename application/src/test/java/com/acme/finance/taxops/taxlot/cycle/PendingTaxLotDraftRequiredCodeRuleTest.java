package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTaxLotDraftRequiredCodeRule rule = new PendingTaxLotDraftRequiredCodeRule("pending tax lot draft needs a value");
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
