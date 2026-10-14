package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;

/** A rule a scheduled tax return review must pass. Check returns its problems, or none. */
public interface ScheduledTaxReturnReviewRule {
    List<String> check(ScheduledTaxReturnReview item);
}
