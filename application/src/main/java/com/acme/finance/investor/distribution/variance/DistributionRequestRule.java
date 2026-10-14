package com.acme.finance.investor.distribution.variance;

import java.util.List;

/** A rule a distribution request must pass. Check returns its problems, or none. */
public interface DistributionRequestRule {
    List<String> check(DistributionRequest item);
}
