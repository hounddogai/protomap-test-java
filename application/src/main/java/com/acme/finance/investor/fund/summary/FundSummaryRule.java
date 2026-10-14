package com.acme.finance.investor.fund.summary;

import java.util.List;

/** A rule a fund summary must pass. Check returns its problems, or none. */
public interface FundSummaryRule {
    List<String> check(FundSummary item);
}
