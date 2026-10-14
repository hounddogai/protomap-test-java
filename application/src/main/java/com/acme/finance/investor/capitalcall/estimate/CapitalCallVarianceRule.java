package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

/** A rule a capital call variance must pass. Check returns its problems, or none. */
public interface CapitalCallVarianceRule {
    List<String> check(CapitalCallVariance item);
}
