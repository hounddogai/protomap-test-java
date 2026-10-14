package com.acme.finance.investor.distribution.target;

import java.util.List;

/** A rule a distribution manifest must pass. Check returns its problems, or none. */
public interface DistributionManifestRule {
    List<String> check(DistributionManifest item);
}
