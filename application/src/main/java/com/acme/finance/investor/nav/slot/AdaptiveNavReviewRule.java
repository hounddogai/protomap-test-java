package com.acme.finance.investor.nav.slot;

import java.util.List;

/** A rule a adaptive nav review must pass. Check returns its problems, or none. */
public interface AdaptiveNavReviewRule {
    List<String> check(AdaptiveNavReview item);
}
