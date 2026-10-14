package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TaxLotGroupRequiredTitleRule rule = new TaxLotGroupRequiredTitleRule("tax lot group needs an entry");
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
