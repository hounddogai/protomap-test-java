package com.acme.finance.fpna.variance.baseline;

import java.util.List;

/** A rule a variance baseline must pass. Check returns its problems, or none. */
public interface VarianceBaselineRule {
    List<String> check(VarianceBaseline item);
}
