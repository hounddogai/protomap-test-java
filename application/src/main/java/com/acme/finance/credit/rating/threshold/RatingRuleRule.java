package com.acme.finance.credit.rating.threshold;

import java.util.List;

/** A rule a rating rule must pass. Check returns its problems, or none. */
public interface RatingRuleRule {
    List<String> check(RatingRule item);
}
