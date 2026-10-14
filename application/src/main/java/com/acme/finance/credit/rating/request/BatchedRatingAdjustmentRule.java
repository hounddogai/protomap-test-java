package com.acme.finance.credit.rating.request;

import java.util.List;

/** A rule a batched rating adjustment must pass. Check returns its problems, or none. */
public interface BatchedRatingAdjustmentRule {
    List<String> check(BatchedRatingAdjustment item);
}
