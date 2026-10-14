package com.acme.finance.investor.nav.review;

import java.util.List;

/** A rule a nav review must pass. Check returns its problems, or none. */
public interface NavReviewRule {
    List<String> check(NavReview item);
}
