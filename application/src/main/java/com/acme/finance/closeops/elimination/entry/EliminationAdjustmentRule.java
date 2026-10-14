package com.acme.finance.closeops.elimination.entry;

import java.util.List;

/** A rule a elimination adjustment must pass. Check returns its problems, or none. */
public interface EliminationAdjustmentRule {
    List<String> check(EliminationAdjustment item);
}
