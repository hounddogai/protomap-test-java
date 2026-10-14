package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRollupRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RenewalRollupRequiredFiscalPeriodRule rule = new RenewalRollupRequiredFiscalPeriodRule("renewal rollup needs this field");
        RenewalRollup item = RenewalRollups.newRenewalRollup("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
