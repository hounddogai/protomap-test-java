package com.acme.finance.investor.distribution.assignment;

import java.util.List;

/** A rule a strict distribution assignment must pass. Check returns its problems, or none. */
public interface StrictDistributionAssignmentRule {
    List<String> check(StrictDistributionAssignment item);
}
