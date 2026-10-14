package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceLedgerNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePriceLedgerNameLengthRule rule = new StandalonePriceLedgerNameLengthRule(120);
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
