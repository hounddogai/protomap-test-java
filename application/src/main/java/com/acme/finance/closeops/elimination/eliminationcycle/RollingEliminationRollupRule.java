package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;

/** A rule a rolling elimination rollup must pass. Check returns its problems, or none. */
public interface RollingEliminationRollupRule {
    List<String> check(RollingEliminationRollup item);
}
