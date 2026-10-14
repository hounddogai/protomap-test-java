package com.acme.finance.credit.limitbreach.metric;

import java.util.List;

/** A rule a manual limit breach group must pass. Check returns its problems, or none. */
public interface ManualLimitBreachGroupRule {
    List<String> check(ManualLimitBreachGroup item);
}
