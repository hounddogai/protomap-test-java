package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StandalonePriceAssignmentQuantityRangeRule rule = new StandalonePriceAssignmentQuantityRangeRule(32, 80);
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
