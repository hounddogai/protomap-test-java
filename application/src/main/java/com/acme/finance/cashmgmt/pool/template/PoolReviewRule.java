package com.acme.finance.cashmgmt.pool.template;

import java.util.List;

/** A rule a pool review must pass. Check returns its problems, or none. */
public interface PoolReviewRule {
    List<String> check(PoolReview item);
}
