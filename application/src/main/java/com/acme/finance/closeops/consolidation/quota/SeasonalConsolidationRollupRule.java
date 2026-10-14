package com.acme.finance.closeops.consolidation.quota;

import java.util.List;

/** A rule a seasonal consolidation rollup must pass. Check returns its problems, or none. */
public interface SeasonalConsolidationRollupRule {
    List<String> check(SeasonalConsolidationRollup item);
}
