package com.acme.finance.investor.fund.recorditem;

import java.util.List;

/** A rule a fund threshold must pass. Check returns its problems, or none. */
public interface FundThresholdRule {
    List<String> check(FundThreshold item);
}
