package com.acme.finance.closeops.consolidation.target;

import java.util.List;

/** A rule a consolidation target must pass. Check returns its problems, or none. */
public interface ConsolidationTargetRule {
    List<String> check(ConsolidationTarget item);
}
