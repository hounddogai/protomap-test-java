package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        GlobalDriverLedgerFloorValueRangeRule rule = new GlobalDriverLedgerFloorValueRangeRule(5.7, 2144.7);
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("x", "y");
        item.setFloorValue(2146.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
