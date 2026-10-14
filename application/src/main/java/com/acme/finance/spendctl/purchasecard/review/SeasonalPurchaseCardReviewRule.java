package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;

/** A rule a seasonal purchase card review must pass. Check returns its problems, or none. */
public interface SeasonalPurchaseCardReviewRule {
    List<String> check(SeasonalPurchaseCardReview item);
}
