package com.acme.finance.taxops.taxreturn.window;

import java.util.List;

/** A rule a tax return review must pass. Check returns its problems, or none. */
public interface TaxReturnReviewRule {
    List<String> check(TaxReturnReview item);
}
