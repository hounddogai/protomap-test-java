package com.acme.finance.investor.distribution.batch;

import java.util.List;

/** A rule a distribution batch must pass. Check returns its problems, or none. */
public interface DistributionBatchRule {
    List<String> check(DistributionBatch item);
}
