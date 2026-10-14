package com.acme.finance.leasing.amortization.variance;

import java.util.List;

/** A rule a amortization variance must pass. Check returns its problems, or none. */
public interface AmortizationVarianceRule {
    List<String> check(AmortizationVariance item);
}
