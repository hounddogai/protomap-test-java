package com.acme.finance.closeops.elimination.segment;

import java.util.List;

/** A rule a legacy elimination rollup must pass. Check returns its problems, or none. */
public interface LegacyEliminationRollupRule {
    List<String> check(LegacyEliminationRollup item);
}
