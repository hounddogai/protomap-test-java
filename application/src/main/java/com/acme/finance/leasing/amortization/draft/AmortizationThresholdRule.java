package com.acme.finance.leasing.amortization.draft;

import java.util.List;

/** A rule a amortization threshold must pass. Check returns its problems, or none. */
public interface AmortizationThresholdRule {
    List<String> check(AmortizationThreshold item);
}
