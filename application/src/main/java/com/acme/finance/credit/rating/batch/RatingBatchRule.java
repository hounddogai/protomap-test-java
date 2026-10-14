package com.acme.finance.credit.rating.batch;

import java.util.List;

/** A rule a rating batch must pass. Check returns its problems, or none. */
public interface RatingBatchRule {
    List<String> check(RatingBatch item);
}
