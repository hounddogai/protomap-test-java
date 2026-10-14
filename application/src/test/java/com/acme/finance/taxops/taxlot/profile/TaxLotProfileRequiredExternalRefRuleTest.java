package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotProfileRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        TaxLotProfileRequiredExternalRefRule rule = new TaxLotProfileRequiredExternalRefRule("tax lot profile needs an entry");
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
