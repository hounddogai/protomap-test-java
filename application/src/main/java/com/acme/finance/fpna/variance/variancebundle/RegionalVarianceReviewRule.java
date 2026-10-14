package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;

/** A rule a regional variance review must pass. Check returns its problems, or none. */
public interface RegionalVarianceReviewRule {
    List<String> check(RegionalVarianceReview item);
}
