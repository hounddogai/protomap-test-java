package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

/** A rule a fallback distribution manifest must pass. Check returns its problems, or none. */
public interface FallbackDistributionManifestRule {
    List<String> check(FallbackDistributionManifest item);
}
