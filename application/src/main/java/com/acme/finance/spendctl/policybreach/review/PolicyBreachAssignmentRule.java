package com.acme.finance.spendctl.policybreach.review;

import java.util.List;

/** A rule a policy breach assignment must pass. Check returns its problems, or none. */
public interface PolicyBreachAssignmentRule {
    List<String> check(PolicyBreachAssignment item);
}
