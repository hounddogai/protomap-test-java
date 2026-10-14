package com.acme.finance.credit.rating.metric;

import java.util.List;

/** A rule a pending rating metric must pass. Check returns its problems, or none. */
public interface PendingRatingMetricRule {
    List<String> check(PendingRatingMetric item);
}
