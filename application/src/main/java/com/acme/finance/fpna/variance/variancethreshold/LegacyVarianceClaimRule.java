package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;

/** A rule a legacy variance claim must pass. Check returns its problems, or none. */
public interface LegacyVarianceClaimRule {
    List<String> check(LegacyVarianceClaim item);
}
