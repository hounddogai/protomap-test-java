package com.acme.finance.leasing.amortization.notice;

import java.util.List;

/** A rule a pending amortization variance must pass. Check returns its problems, or none. */
public interface PendingAmortizationVarianceRule {
    List<String> check(PendingAmortizationVariance item);
}
