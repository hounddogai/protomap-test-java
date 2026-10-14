package com.acme.finance.fpna.variance.variancemanifest;

import java.util.List;

/** A rule a fallback variance manifest must pass. Check returns its problems, or none. */
public interface FallbackVarianceManifestRule {
    List<String> check(FallbackVarianceManifest item);
}
