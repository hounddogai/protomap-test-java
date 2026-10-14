package com.acme.finance.taxops.withholding.schedule;

import java.util.List;

/** A rule a batched withholding threshold must pass. Check returns its problems, or none. */
public interface BatchedWithholdingThresholdRule {
    List<String> check(BatchedWithholdingThreshold item);
}
