package com.acme.finance.investor.distribution.manifest;

import java.util.List;

/** A rule a pending distribution manifest must pass. Check returns its problems, or none. */
public interface PendingDistributionManifestRule {
    List<String> check(PendingDistributionManifest item);
}
