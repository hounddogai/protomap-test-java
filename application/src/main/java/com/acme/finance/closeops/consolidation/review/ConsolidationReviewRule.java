package com.acme.finance.closeops.consolidation.review;

import java.util.List;

/** A rule a consolidation review must pass. Check returns its problems, or none. */
public interface ConsolidationReviewRule {
    List<String> check(ConsolidationReview item);
}
