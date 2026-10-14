package com.acme.finance.closeops.accrual.ledger;

import java.util.List;

/** A rule a accrual review must pass. Check returns its problems, or none. */
public interface AccrualReviewRule {
    List<String> check(AccrualReview item);
}
