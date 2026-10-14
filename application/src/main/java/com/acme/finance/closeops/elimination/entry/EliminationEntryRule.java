package com.acme.finance.closeops.elimination.entry;

import java.util.List;

/** A rule a elimination entry must pass. Check returns its problems, or none. */
public interface EliminationEntryRule {
    List<String> check(EliminationEntry item);
}
