package com.acme.finance.closeops.periodclose.rule;

import java.util.List;

/** A rule a period close assignment must pass. Check returns its problems, or none. */
public interface PeriodCloseAssignmentRule {
    List<String> check(PeriodCloseAssignment item);
}
