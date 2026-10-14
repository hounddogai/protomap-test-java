package com.acme.finance.investor.fund.claim;

import java.util.List;

/** A rule a fund batch must pass. Check returns its problems, or none. */
public interface FundBatchRule {
    List<String> check(FundBatch item);
}
