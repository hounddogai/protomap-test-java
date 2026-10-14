package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;

/** A rule a headcount plan review must pass. Check returns its problems, or none. */
public interface HeadcountPlanReviewRule {
    List<String> check(HeadcountPlanReview item);
}
