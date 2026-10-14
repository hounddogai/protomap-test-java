package com.acme.finance.credit.creditline.assignment;

import java.util.List;

/** A rule a weighted credit line assignment must pass. Check returns its problems, or none. */
public interface WeightedCreditLineAssignmentRule {
    List<String> check(WeightedCreditLineAssignment item);
}
