package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.List;

/** A rule a batched period close bundle must pass. Check returns its problems, or none. */
public interface BatchedPeriodCloseBundleRule {
    List<String> check(BatchedPeriodCloseBundle item);
}
