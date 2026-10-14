package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;

/** A rule a sweep review must pass. Check returns its problems, or none. */
public interface SweepReviewRule {
    List<String> check(SweepReview item);
}
