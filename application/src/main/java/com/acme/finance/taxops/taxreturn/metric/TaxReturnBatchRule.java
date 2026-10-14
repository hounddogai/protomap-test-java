package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

/** A rule a tax return batch must pass. Check returns its problems, or none. */
public interface TaxReturnBatchRule {
    List<String> check(TaxReturnBatch item);
}
