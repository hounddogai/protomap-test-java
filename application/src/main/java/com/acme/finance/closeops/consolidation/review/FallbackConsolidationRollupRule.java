package com.acme.finance.closeops.consolidation.review;

import java.util.List;

/** A rule a fallback consolidation rollup must pass. Check returns its problems, or none. */
public interface FallbackConsolidationRollupRule {
    List<String> check(FallbackConsolidationRollup item);
}
