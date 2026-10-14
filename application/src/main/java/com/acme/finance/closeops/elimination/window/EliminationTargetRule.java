package com.acme.finance.closeops.elimination.window;

import java.util.List;

/** A rule a elimination target must pass. Check returns its problems, or none. */
public interface EliminationTargetRule {
    List<String> check(EliminationTarget item);
}
