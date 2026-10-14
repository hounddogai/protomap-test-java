package com.acme.finance.leasing.amortization.reservation;

import java.util.List;

/** A rule a amortization estimate must pass. Check returns its problems, or none. */
public interface AmortizationEstimateRule {
    List<String> check(AmortizationEstimate item);
}
