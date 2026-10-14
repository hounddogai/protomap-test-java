package com.acme.finance.credit.limitbreach.review;

import java.util.List;

/** A rule a limit breach template must pass. Check returns its problems, or none. */
public interface LimitBreachTemplateRule {
    List<String> check(LimitBreachTemplate item);
}
