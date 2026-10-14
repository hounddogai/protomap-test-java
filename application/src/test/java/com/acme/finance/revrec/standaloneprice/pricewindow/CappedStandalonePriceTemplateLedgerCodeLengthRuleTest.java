package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CappedStandalonePriceTemplateLedgerCodeLengthRule rule = new CappedStandalonePriceTemplateLedgerCodeLengthRule(32);
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
