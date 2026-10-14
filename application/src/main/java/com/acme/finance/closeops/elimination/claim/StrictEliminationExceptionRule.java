package com.acme.finance.closeops.elimination.claim;

import java.util.List;

/** A rule a strict elimination exception must pass. Check returns its problems, or none. */
public interface StrictEliminationExceptionRule {
    List<String> check(StrictEliminationException item);
}
