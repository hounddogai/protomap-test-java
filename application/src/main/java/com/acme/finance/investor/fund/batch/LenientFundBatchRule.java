package com.acme.finance.investor.fund.batch;

import java.util.List;

/** A rule a lenient fund batch must pass. Check returns its problems, or none. */
public interface LenientFundBatchRule {
    List<String> check(LenientFundBatch item);
}
