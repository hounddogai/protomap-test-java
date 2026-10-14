package com.acme.finance.fpna.planversion.request;

import java.util.List;

/** A rule a plan version review must pass. Check returns its problems, or none. */
public interface PlanVersionReviewRule {
    List<String> check(PlanVersionReview item);
}
