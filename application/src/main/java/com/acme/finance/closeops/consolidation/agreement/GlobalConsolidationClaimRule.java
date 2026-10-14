package com.acme.finance.closeops.consolidation.agreement;

import java.util.List;

/** A rule a global consolidation claim must pass. Check returns its problems, or none. */
public interface GlobalConsolidationClaimRule {
    List<String> check(GlobalConsolidationClaim item);
}
