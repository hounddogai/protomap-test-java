package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;

/** A rule a legacy capital call variance must pass. Check returns its problems, or none. */
public interface LegacyCapitalCallVarianceRule {
    List<String> check(LegacyCapitalCallVariance item);
}
