package com.acme.finance.closeops.elimination.draft;

import java.util.List;

/** A rule a batched elimination variance must pass. Check returns its problems, or none. */
public interface BatchedEliminationVarianceRule {
    List<String> check(BatchedEliminationVariance item);
}
