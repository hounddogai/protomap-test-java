package com.acme.finance.fpna.variance.bundle;

import java.util.List;

/** A rule a variance bundle must pass. Check returns its problems, or none. */
public interface VarianceBundleRule {
    List<String> check(VarianceBundle item);
}
