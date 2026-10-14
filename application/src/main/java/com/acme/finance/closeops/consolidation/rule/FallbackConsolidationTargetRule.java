package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

/** A rule a fallback consolidation target must pass. Check returns its problems, or none. */
public interface FallbackConsolidationTargetRule {
    List<String> check(FallbackConsolidationTarget item);
}
