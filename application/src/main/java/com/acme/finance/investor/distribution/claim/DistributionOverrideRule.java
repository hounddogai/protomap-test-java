package com.acme.finance.investor.distribution.claim;

import java.util.List;

/** A rule a distribution override must pass. Check returns its problems, or none. */
public interface DistributionOverrideRule {
    List<String> check(DistributionOverride item);
}
