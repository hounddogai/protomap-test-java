package com.acme.finance.credit.covenant.template;

import java.util.List;

/** A rule a covenant assignment must pass. Check returns its problems, or none. */
public interface CovenantAssignmentRule {
    List<String> check(CovenantAssignment item);
}
