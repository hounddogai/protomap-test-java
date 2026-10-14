package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;

/** A rule a statutory return assignment must pass. Check returns its problems, or none. */
public interface StatutoryReturnAssignmentRule {
    List<String> check(StatutoryReturnAssignment item);
}
