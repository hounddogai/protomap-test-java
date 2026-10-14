package com.acme.finance.leasing.amortization.exception;

import java.util.List;

/** A rule a lenient amortization summary must pass. Check returns its problems, or none. */
public interface LenientAmortizationSummaryRule {
    List<String> check(LenientAmortizationSummary item);
}
