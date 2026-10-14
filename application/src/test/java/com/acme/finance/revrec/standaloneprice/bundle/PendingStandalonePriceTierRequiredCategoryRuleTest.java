package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceTierRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PendingStandalonePriceTierRequiredCategoryRule rule = new PendingStandalonePriceTierRequiredCategoryRule("pending standalone price tier needs an entry");
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
