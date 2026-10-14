package com.acme.finance.taxops.withholding.estimate;

import java.util.List;

/** A rule a batched withholding estimate must pass. Check returns its problems, or none. */
public interface BatchedWithholdingEstimateRule {
    List<String> check(BatchedWithholdingEstimate item);
}
