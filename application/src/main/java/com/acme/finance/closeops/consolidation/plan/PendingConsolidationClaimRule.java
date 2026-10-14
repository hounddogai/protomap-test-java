package com.acme.finance.closeops.consolidation.plan;

import java.util.List;

/** A rule a pending consolidation claim must pass. Check returns its problems, or none. */
public interface PendingConsolidationClaimRule {
    List<String> check(PendingConsolidationClaim item);
}
