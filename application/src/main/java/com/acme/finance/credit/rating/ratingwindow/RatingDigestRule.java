package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;

/** A rule a rating digest must pass. Check returns its problems, or none. */
public interface RatingDigestRule {
    List<String> check(RatingDigest item);
}
