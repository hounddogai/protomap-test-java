package com.acme.finance.fpna.variance.target;

import java.util.List;

/** A rule a tiered variance policy must pass. Check returns its problems, or none. */
public interface TieredVariancePolicyRule {
    List<String> check(TieredVariancePolicy item);
}
