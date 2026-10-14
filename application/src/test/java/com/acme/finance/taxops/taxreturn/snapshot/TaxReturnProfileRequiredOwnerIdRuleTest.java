package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProfileRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        TaxReturnProfileRequiredOwnerIdRule rule = new TaxReturnProfileRequiredOwnerIdRule("tax return profile needs a value");
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
