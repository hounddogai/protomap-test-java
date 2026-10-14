package com.acme.finance.investor.distribution.claim;

import java.util.List;

/** A rule a distribution claim must pass. Check returns its problems, or none. */
public interface DistributionClaimRule {
    List<String> check(DistributionClaim item);
}
