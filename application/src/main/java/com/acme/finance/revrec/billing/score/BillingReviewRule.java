package com.acme.finance.revrec.billing.score;

import java.util.List;

/** A rule a billing review must pass. Check returns its problems, or none. */
public interface BillingReviewRule {
    List<String> check(BillingReview item);
}
