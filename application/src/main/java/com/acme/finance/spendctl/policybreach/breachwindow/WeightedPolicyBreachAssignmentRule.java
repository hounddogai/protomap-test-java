package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;

/** A rule a weighted policy breach assignment must pass. Check returns its problems, or none. */
public interface WeightedPolicyBreachAssignmentRule {
    List<String> check(WeightedPolicyBreachAssignment item);
}
