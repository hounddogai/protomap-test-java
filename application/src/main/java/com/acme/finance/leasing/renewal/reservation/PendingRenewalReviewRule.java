package com.acme.finance.leasing.renewal.reservation;

import java.util.List;

/** A rule a pending renewal review must pass. Check returns its problems, or none. */
public interface PendingRenewalReviewRule {
    List<String> check(PendingRenewalReview item);
}
