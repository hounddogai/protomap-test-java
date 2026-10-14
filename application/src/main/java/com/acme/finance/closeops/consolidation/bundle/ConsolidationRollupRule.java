package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;

/** A rule a consolidation rollup must pass. Check returns its problems, or none. */
public interface ConsolidationRollupRule {
    List<String> check(ConsolidationRollup item);
}
