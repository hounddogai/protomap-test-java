package com.acme.finance.taxops.withholding.slot;

import java.util.List;

/** A rule a withholding estimate must pass. Check returns its problems, or none. */
public interface WithholdingEstimateRule {
    List<String> check(WithholdingEstimate item);
}
