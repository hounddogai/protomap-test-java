package com.acme.finance.fpna.variance.profile;

import java.util.List;

/** A rule a pending variance policy must pass. Check returns its problems, or none. */
public interface PendingVariancePolicyRule {
    List<String> check(PendingVariancePolicy item);
}
