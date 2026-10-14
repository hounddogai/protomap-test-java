package com.acme.finance.fpna.variance.target;

import java.util.List;

/** A rule a legacy variance target must pass. Check returns its problems, or none. */
public interface LegacyVarianceTargetRule {
    List<String> check(LegacyVarianceTarget item);
}
