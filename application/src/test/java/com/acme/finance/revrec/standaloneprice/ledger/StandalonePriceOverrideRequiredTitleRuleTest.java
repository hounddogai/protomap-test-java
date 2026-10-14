package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StandalonePriceOverrideRequiredTitleRule rule = new StandalonePriceOverrideRequiredTitleRule("standalone price override needs an entry");
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
