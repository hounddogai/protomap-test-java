package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceLedgerCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        StandalonePriceLedgerCapacityRangeRule rule = new StandalonePriceLedgerCapacityRangeRule(1000, 3600);
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
