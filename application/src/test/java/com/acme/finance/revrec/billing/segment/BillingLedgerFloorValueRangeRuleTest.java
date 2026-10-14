package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingLedgerFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        BillingLedgerFloorValueRangeRule rule = new BillingLedgerFloorValueRangeRule(5.0, 678.8);
        BillingLedger item = BillingLedgers.newBillingLedger("x", "y");
        item.setFloorValue(680.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
