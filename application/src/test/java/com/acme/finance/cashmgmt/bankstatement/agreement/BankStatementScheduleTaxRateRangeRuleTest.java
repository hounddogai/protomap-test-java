package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementScheduleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        BankStatementScheduleTaxRateRangeRule rule = new BankStatementScheduleTaxRateRangeRule(7.1, 1838.4);
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("x", "y");
        item.setTaxRate(1839.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
