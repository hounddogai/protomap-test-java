package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;

/** A rule a batched headcount plan review must pass. Check returns its problems, or none. */
public interface BatchedHeadcountPlanReviewRule {
    List<String> check(BatchedHeadcountPlanReview item);
}
