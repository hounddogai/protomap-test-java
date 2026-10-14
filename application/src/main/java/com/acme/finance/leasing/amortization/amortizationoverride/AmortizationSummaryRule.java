package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;

/** A rule a amortization summary must pass. Check returns its problems, or none. */
public interface AmortizationSummaryRule {
    List<String> check(AmortizationSummary item);
}
