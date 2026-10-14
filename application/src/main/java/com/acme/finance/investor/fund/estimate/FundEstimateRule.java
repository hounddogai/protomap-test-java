package com.acme.finance.investor.fund.estimate;

import java.util.List;

/** A rule a fund estimate must pass. Check returns its problems, or none. */
public interface FundEstimateRule {
    List<String> check(FundEstimate item);
}
