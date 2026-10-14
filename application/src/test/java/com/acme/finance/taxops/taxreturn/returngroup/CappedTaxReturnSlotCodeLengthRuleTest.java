package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedTaxReturnSlotCodeLengthRule rule = new CappedTaxReturnSlotCodeLengthRule(120);
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
