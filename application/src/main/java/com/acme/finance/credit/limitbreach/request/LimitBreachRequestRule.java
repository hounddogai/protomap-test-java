package com.acme.finance.credit.limitbreach.request;

import java.util.List;

/** A rule a limit breach request must pass. Check returns its problems, or none. */
public interface LimitBreachRequestRule {
    List<String> check(LimitBreachRequest item);
}
