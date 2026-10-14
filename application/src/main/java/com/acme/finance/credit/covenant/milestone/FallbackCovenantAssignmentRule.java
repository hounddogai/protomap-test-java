package com.acme.finance.credit.covenant.milestone;

import java.util.List;

/** A rule a fallback covenant assignment must pass. Check returns its problems, or none. */
public interface FallbackCovenantAssignmentRule {
    List<String> check(FallbackCovenantAssignment item);
}
