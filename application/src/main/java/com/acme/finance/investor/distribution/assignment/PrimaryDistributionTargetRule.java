package com.acme.finance.investor.distribution.assignment;

import java.util.List;

/** A rule a primary distribution target must pass. Check returns its problems, or none. */
public interface PrimaryDistributionTargetRule {
    List<String> check(PrimaryDistributionTarget item);
}
