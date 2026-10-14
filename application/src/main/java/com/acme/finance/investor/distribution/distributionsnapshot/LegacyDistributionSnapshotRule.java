package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;

/** A rule a legacy distribution snapshot must pass. Check returns its problems, or none. */
public interface LegacyDistributionSnapshotRule {
    List<String> check(LegacyDistributionSnapshot item);
}
