package com.acme.finance.credit.rating.window;

import java.util.List;

/** A rule a adaptive rating rule must pass. Check returns its problems, or none. */
public interface AdaptiveRatingRuleRule {
    List<String> check(AdaptiveRatingRule item);
}
