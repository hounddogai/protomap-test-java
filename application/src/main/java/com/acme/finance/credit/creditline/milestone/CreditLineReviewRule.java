package com.acme.finance.credit.creditline.milestone;

import java.util.List;

/** A rule a credit line review must pass. Check returns its problems, or none. */
public interface CreditLineReviewRule {
    List<String> check(CreditLineReview item);
}
