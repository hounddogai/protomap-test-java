package com.acme.finance.spendctl.receipt.review;

import java.util.List;

/** A rule a primary receipt review must pass. Check returns its problems, or none. */
public interface PrimaryReceiptReviewRule {
    List<String> check(PrimaryReceiptReview item);
}
