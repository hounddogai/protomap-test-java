package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAmortizationVarianceRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PendingAmortizationVarianceRequiredCategoryRule rule = new PendingAmortizationVarianceRequiredCategoryRule("pending amortization variance needs this field");
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
