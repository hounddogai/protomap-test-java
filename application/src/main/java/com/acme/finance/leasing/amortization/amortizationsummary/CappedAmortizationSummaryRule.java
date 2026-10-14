package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

/** A rule a capped amortization summary must pass. Check returns its problems, or none. */
public interface CappedAmortizationSummaryRule {
    List<String> check(CappedAmortizationSummary item);
}
