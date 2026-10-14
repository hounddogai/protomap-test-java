package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceAllocationCodeLengthRule rule = new StandalonePriceAllocationCodeLengthRule(32);
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
