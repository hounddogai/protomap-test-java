package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProfileCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        TaxReturnProfileCostCenterLengthRule rule = new TaxReturnProfileCostCenterLengthRule(3600);
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
