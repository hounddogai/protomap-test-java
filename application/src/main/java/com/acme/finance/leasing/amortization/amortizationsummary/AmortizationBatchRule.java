package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

/** A rule a amortization batch must pass. Check returns its problems, or none. */
public interface AmortizationBatchRule {
    List<String> check(AmortizationBatch item);
}
