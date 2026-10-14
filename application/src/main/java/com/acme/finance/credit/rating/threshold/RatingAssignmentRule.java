package com.acme.finance.credit.rating.threshold;

import java.util.List;

/** A rule a rating assignment must pass. Check returns its problems, or none. */
public interface RatingAssignmentRule {
    List<String> check(RatingAssignment item);
}
