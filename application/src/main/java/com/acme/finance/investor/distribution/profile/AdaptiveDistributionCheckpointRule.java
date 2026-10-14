package com.acme.finance.investor.distribution.profile;

import java.util.List;

/** A rule a adaptive distribution checkpoint must pass. Check returns its problems, or none. */
public interface AdaptiveDistributionCheckpointRule {
    List<String> check(AdaptiveDistributionCheckpoint item);
}
