package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotGroupRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        TaxLotGroupRequiredCurrencyRule rule = new TaxLotGroupRequiredCurrencyRule("tax lot group needs an entry");
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
