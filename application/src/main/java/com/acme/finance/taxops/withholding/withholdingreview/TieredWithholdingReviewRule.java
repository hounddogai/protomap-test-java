package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;

/** A rule a tiered withholding review must pass. Check returns its problems, or none. */
public interface TieredWithholdingReviewRule {
    List<String> check(TieredWithholdingReview item);
}
