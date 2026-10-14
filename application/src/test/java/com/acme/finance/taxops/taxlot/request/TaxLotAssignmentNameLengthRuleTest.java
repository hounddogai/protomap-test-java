package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotAssignmentNameLengthRule rule = new TaxLotAssignmentNameLengthRule(1000);
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
