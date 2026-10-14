package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.List;

/** A rule a batched elimination policy must pass. Check returns its problems, or none. */
public interface BatchedEliminationPolicyRule {
    List<String> check(BatchedEliminationPolicy item);
}
