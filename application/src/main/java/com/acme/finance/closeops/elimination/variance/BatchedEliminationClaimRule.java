package com.acme.finance.closeops.elimination.variance;

import java.util.List;

/** A rule a batched elimination claim must pass. Check returns its problems, or none. */
public interface BatchedEliminationClaimRule {
    List<String> check(BatchedEliminationClaim item);
}
