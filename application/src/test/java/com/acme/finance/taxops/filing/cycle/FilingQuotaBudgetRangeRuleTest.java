package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingQuotaBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        FilingQuotaBudgetRangeRule rule = new FilingQuotaBudgetRangeRule(1.5, 1557.7);
        FilingQuota item = FilingQuotas.newFilingQuota("x", "y");
        item.setBudget(1559.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
