package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceDraftLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        StandalonePriceDraftLedgerCodeLengthRule rule = new StandalonePriceDraftLedgerCodeLengthRule(1000);
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
