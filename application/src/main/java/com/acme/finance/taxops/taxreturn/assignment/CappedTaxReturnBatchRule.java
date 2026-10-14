package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;

/** A rule a capped tax return batch must pass. Check returns its problems, or none. */
public interface CappedTaxReturnBatchRule {
    List<String> check(CappedTaxReturnBatch item);
}
