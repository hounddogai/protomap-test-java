package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

/** A rule a distribution snapshot must pass. Check returns its problems, or none. */
public interface DistributionSnapshotRule {
    List<String> check(DistributionSnapshot item);
}
