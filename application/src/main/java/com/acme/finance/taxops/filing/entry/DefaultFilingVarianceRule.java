package com.acme.finance.taxops.filing.entry;

import java.util.List;

/** A rule a default filing variance must pass. Check returns its problems, or none. */
public interface DefaultFilingVarianceRule {
    List<String> check(DefaultFilingVariance item);
}
