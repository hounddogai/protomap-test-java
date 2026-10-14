package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

/** A rule a distribution entry must pass. Check returns its problems, or none. */
public interface DistributionEntryRule {
    List<String> check(DistributionEntry item);
}
