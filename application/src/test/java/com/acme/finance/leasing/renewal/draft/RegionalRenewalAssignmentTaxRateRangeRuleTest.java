package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        RegionalRenewalAssignmentTaxRateRangeRule rule = new RegionalRenewalAssignmentTaxRateRangeRule(9.3, 794.2);
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("x", "y");
        item.setTaxRate(795.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
