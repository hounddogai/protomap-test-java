package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;

/** A rule a adaptive consolidation target must pass. Check returns its problems, or none. */
public interface AdaptiveConsolidationTargetRule {
    List<String> check(AdaptiveConsolidationTarget item);
}
