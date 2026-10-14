package com.acme.finance.credit.rating.threshold;

import java.util.List;

/** A rule a rating threshold must pass. Check returns its problems, or none. */
public interface RatingThresholdRule {
    List<String> check(RatingThreshold item);
}
