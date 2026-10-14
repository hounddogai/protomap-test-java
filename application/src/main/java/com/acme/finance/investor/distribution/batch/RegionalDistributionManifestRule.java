package com.acme.finance.investor.distribution.batch;

import java.util.List;

/** A rule a regional distribution manifest must pass. Check returns its problems, or none. */
public interface RegionalDistributionManifestRule {
    List<String> check(RegionalDistributionManifest item);
}
