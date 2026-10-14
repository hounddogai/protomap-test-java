package com.acme.finance.fpna.variance.profile;

import java.util.List;

/** A rule a legacy variance profile must pass. Check returns its problems, or none. */
public interface LegacyVarianceProfileRule {
    List<String> check(LegacyVarianceProfile item);
}
