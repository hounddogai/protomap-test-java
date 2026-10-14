package com.acme.finance.investor.fund.metric;

import java.util.List;

/** A rule a fund variance must pass. Check returns its problems, or none. */
public interface FundVarianceRule {
    List<String> check(FundVariance item);
}
