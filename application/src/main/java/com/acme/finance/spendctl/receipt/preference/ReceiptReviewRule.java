package com.acme.finance.spendctl.receipt.preference;

import java.util.List;

/** A rule a receipt review must pass. Check returns its problems, or none. */
public interface ReceiptReviewRule {
    List<String> check(ReceiptReview item);
}
