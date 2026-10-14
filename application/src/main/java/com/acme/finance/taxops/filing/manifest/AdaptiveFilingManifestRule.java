package com.acme.finance.taxops.filing.manifest;

import java.util.List;

/** A rule a adaptive filing manifest must pass. Check returns its problems, or none. */
public interface AdaptiveFilingManifestRule {
    List<String> check(AdaptiveFilingManifest item);
}
