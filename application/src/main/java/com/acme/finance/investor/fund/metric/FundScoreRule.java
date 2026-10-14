package com.acme.finance.investor.fund.metric;

import java.util.List;

/** A rule a fund score must pass. Check returns its problems, or none. */
public interface FundScoreRule {
    List<String> check(FundScore item);
}
