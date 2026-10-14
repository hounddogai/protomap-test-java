package com.acme.finance.fpna.variance.profile;

import java.util.List;

/** A rule a adaptive variance profile must pass. Check returns its problems, or none. */
public interface AdaptiveVarianceProfileRule {
    List<String> check(AdaptiveVarianceProfile item);
}
