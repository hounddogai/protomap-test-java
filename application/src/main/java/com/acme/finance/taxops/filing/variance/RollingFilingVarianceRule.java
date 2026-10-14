package com.acme.finance.taxops.filing.variance;

import java.util.List;

/** A rule a rolling filing variance must pass. Check returns its problems, or none. */
public interface RollingFilingVarianceRule {
    List<String> check(RollingFilingVariance item);
}
