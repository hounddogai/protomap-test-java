package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;

/** A rule a scheduled consolidation claim must pass. Check returns its problems, or none. */
public interface ScheduledConsolidationClaimRule {
    List<String> check(ScheduledConsolidationClaim item);
}
