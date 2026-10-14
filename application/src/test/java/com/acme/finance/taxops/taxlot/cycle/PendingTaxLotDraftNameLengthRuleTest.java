package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingTaxLotDraftNameLengthRule rule = new PendingTaxLotDraftNameLengthRule(1000);
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
