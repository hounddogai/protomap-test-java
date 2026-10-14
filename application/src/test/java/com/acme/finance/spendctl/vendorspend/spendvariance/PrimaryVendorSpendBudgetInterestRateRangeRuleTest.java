package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PrimaryVendorSpendBudgetInterestRateRangeRule rule = new PrimaryVendorSpendBudgetInterestRateRangeRule(9.7, 653.5);
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("x", "y");
        item.setInterestRate(655.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
