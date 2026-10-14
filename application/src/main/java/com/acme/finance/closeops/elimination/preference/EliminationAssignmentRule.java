package com.acme.finance.closeops.elimination.preference;

import java.util.List;

/** A rule a elimination assignment must pass. Check returns its problems, or none. */
public interface EliminationAssignmentRule {
    List<String> check(EliminationAssignment item);
}
