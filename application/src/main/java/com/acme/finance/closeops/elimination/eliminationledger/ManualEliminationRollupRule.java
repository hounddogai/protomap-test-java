package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;

/** A rule a manual elimination rollup must pass. Check returns its problems, or none. */
public interface ManualEliminationRollupRule {
    List<String> check(ManualEliminationRollup item);
}
