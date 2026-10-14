package com.acme.finance.investor.distribution.proposal;

import java.util.List;

/** A rule a distribution milestone must pass. Check returns its problems, or none. */
public interface DistributionMilestoneRule {
    List<String> check(DistributionMilestone item);
}
