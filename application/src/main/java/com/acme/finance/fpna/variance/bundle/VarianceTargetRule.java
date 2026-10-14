package com.acme.finance.fpna.variance.bundle;

import java.util.List;

/** A rule a variance target must pass. Check returns its problems, or none. */
public interface VarianceTargetRule {
    List<String> check(VarianceTarget item);
}
