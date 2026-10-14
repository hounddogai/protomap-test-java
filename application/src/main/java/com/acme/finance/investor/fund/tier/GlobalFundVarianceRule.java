package com.acme.finance.investor.fund.tier;

import java.util.List;

/** A rule a global fund variance must pass. Check returns its problems, or none. */
public interface GlobalFundVarianceRule {
    List<String> check(GlobalFundVariance item);
}
