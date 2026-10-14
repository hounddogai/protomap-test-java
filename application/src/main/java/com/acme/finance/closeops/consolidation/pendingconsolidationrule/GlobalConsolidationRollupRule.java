package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.List;

/** A rule a global consolidation rollup must pass. Check returns its problems, or none. */
public interface GlobalConsolidationRollupRule {
    List<String> check(GlobalConsolidationRollup item);
}
