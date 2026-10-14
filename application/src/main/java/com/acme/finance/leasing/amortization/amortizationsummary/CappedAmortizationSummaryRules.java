package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class CappedAmortizationSummaryRules {
    private CappedAmortizationSummaryRules() {}

    public static CappedAmortizationSummaryValidator defaultCappedAmortizationSummaryValidator() {
        return new CappedAmortizationSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedAmortizationSummaryTitleLengthRule(255),
                        new CappedAmortizationSummaryRequiredTitleRule("capped amortization summary needs an entry"),
                        new CappedAmortizationSummaryRequiredCodeRule("capped amortization summary needs this field"),
                        new CappedAmortizationSummaryRequiredSummaryRule("capped amortization summary needs this field"),
                        new CappedAmortizationSummaryInvoiceRefLengthRule(86400))));
    }
}
