package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingWindowInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        BillingWindowInterestRateRangeRule rule = new BillingWindowInterestRateRangeRule(6.1, 3443.7);
        BillingWindow item = BillingWindows.newBillingWindow("x", "y");
        item.setInterestRate(3445.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
