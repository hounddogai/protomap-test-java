package com.acme.finance.leasing.amortization.summary;

import java.util.List;

/** A rule a batched amortization summary must pass. Check returns its problems, or none. */
public interface BatchedAmortizationSummaryRule {
    List<String> check(BatchedAmortizationSummary item);
}
