package com.acme.finance.closeops.elimination.policy;

import java.util.List;

/** A rule a elimination rollup must pass. Check returns its problems, or none. */
public interface EliminationRollupRule {
    List<String> check(EliminationRollup item);
}
