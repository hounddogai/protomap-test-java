package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RegionalVendorSpendLedgerInterestRateRangeRule rule = new RegionalVendorSpendLedgerInterestRateRangeRule(2.2, 4603.2);
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("x", "y");
        item.setInterestRate(4604.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
