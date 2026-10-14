package com.acme.finance.credit.rating.batch;

import java.util.List;

/** A rule a rating metric must pass. Check returns its problems, or none. */
public interface RatingMetricRule {
    List<String> check(RatingMetric item);
}
