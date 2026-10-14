package com.acme.finance.credit.rating.exception;

import java.util.List;

/** A rule a batched rating batch must pass. Check returns its problems, or none. */
public interface BatchedRatingBatchRule {
    List<String> check(BatchedRatingBatch item);
}
