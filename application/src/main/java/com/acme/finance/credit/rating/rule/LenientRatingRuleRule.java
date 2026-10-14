package com.acme.finance.credit.rating.rule;

import java.util.List;

/** A rule a lenient rating rule must pass. Check returns its problems, or none. */
public interface LenientRatingRuleRule {
    List<String> check(LenientRatingRule item);
}
