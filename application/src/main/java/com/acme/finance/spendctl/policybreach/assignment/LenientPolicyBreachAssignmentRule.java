package com.acme.finance.spendctl.policybreach.assignment;

import java.util.List;

/** A rule a lenient policy breach assignment must pass. Check returns its problems, or none. */
public interface LenientPolicyBreachAssignmentRule {
    List<String> check(LenientPolicyBreachAssignment item);
}
