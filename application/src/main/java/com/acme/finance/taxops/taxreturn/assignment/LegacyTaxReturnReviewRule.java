package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;

/** A rule a legacy tax return review must pass. Check returns its problems, or none. */
public interface LegacyTaxReturnReviewRule {
    List<String> check(LegacyTaxReturnReview item);
}
