package com.acme.finance.taxops.withholding.review;

import java.util.List;

/** A rule a withholding review must pass. Check returns its problems, or none. */
public interface WithholdingReviewRule {
    List<String> check(WithholdingReview item);
}
