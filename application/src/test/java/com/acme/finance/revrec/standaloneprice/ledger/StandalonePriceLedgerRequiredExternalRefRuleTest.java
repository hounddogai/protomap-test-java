package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceLedgerRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        StandalonePriceLedgerRequiredExternalRefRule rule = new StandalonePriceLedgerRequiredExternalRefRule("standalone price ledger needs this field");
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
