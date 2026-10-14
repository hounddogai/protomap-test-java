package com.acme.finance.closeops.elimination.window;

import java.util.List;

/** A rule a elimination exception must pass. Check returns its problems, or none. */
public interface EliminationExceptionRule {
    List<String> check(EliminationException item);
}
