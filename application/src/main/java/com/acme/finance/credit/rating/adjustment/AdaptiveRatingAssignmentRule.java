package com.acme.finance.credit.rating.adjustment;

import java.util.List;

/** A rule a adaptive rating assignment must pass. Check returns its problems, or none. */
public interface AdaptiveRatingAssignmentRule {
    List<String> check(AdaptiveRatingAssignment item);
}
