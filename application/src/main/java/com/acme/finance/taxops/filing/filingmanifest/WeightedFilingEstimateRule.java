package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;

/** A rule a weighted filing estimate must pass. Check returns its problems, or none. */
public interface WeightedFilingEstimateRule {
    List<String> check(WeightedFilingEstimate item);
}
