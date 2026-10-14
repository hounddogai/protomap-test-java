package com.acme.finance.taxops.filing.variance;

import java.util.List;

/** A rule a batched filing baseline must pass. Check returns its problems, or none. */
public interface BatchedFilingBaselineRule {
    List<String> check(BatchedFilingBaseline item);
}
