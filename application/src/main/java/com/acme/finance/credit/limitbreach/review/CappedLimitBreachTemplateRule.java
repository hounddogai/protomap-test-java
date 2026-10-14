package com.acme.finance.credit.limitbreach.review;

import java.util.List;

/** A rule a capped limit breach template must pass. Check returns its problems, or none. */
public interface CappedLimitBreachTemplateRule {
    List<String> check(CappedLimitBreachTemplate item);
}
