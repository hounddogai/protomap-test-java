package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public final class PendingAmortizationVarianceRules {
    private PendingAmortizationVarianceRules() {}

    public static PendingAmortizationVarianceValidator defaultPendingAmortizationVarianceValidator() {
        return new PendingAmortizationVarianceValidator(
                new ArrayList<>(List.of(
                        new PendingAmortizationVarianceInvoiceRefLengthRule(80),
                        new PendingAmortizationVarianceRequiredCategoryRule("pending amortization variance needs an entry"),
                        new PendingAmortizationVarianceStartsAtRangeRule(80, 3600))));
    }
}
