package com.acme.finance.taxops.taxlot.exception;

import java.util.List;

/** A rule a tax lot review must pass. Check returns its problems, or none. */
public interface TaxLotReviewRule {
    List<String> check(TaxLotReview item);
}
