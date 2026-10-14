package com.acme.finance.fpna.variance.manifest;

import java.util.List;

/** A rule a manual variance manifest must pass. Check returns its problems, or none. */
public interface ManualVarianceManifestRule {
    List<String> check(ManualVarianceManifest item);
}
