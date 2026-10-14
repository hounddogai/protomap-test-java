package com.acme.finance.fpna.variance.manifest;

import java.util.List;

/** A rule a variance manifest must pass. Check returns its problems, or none. */
public interface VarianceManifestRule {
    List<String> check(VarianceManifest item);
}
