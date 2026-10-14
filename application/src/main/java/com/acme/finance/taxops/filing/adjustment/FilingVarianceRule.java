package com.acme.finance.taxops.filing.adjustment;

import java.util.List;

/** A rule a filing variance must pass. Check returns its problems, or none. */
public interface FilingVarianceRule {
    List<String> check(FilingVariance item);
}
