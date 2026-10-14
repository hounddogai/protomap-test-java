package com.acme.finance.closeops.elimination.variance;

import java.util.List;

/** A rule a pending elimination exception must pass. Check returns its problems, or none. */
public interface PendingEliminationExceptionRule {
    List<String> check(PendingEliminationException item);
}
