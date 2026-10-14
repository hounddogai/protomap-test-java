package com.acme.finance.investor.capitalcall.variance;

import java.util.List;

/** A rule a adaptive capital call variance must pass. Check returns its problems, or none. */
public interface AdaptiveCapitalCallVarianceRule {
    List<String> check(AdaptiveCapitalCallVariance item);
}
