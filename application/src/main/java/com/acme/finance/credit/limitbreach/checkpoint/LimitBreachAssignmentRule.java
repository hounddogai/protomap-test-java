package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;

/** A rule a limit breach assignment must pass. Check returns its problems, or none. */
public interface LimitBreachAssignmentRule {
    List<String> check(LimitBreachAssignment item);
}
