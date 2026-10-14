package com.acme.finance.investor.distribution.target;

import java.util.List;

/** A rule a seasonal distribution target must pass. Check returns its problems, or none. */
public interface SeasonalDistributionTargetRule {
    List<String> check(SeasonalDistributionTarget item);
}
