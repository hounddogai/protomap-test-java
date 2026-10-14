package com.acme.finance.credit.rating.target;

import java.util.List;

/** A rule a rating target must pass. Check returns its problems, or none. */
public interface RatingTargetRule {
    List<String> check(RatingTarget item);
}
