package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;

/** A rule a purchase card review must pass. Check returns its problems, or none. */
public interface PurchaseCardReviewRule {
    List<String> check(PurchaseCardReview item);
}
