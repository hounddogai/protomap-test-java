package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;

/** A rule a batched period close claim must pass. Check returns its problems, or none. */
public interface BatchedPeriodCloseClaimRule {
    List<String> check(BatchedPeriodCloseClaim item);
}
