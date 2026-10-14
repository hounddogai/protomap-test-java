package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.List;

/** A rule a fallback elimination exception must pass. Check returns its problems, or none. */
public interface FallbackEliminationExceptionRule {
    List<String> check(FallbackEliminationException item);
}
