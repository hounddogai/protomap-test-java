package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;

/** A rule a limit breach exception must pass. Check returns its problems, or none. */
public interface LimitBreachExceptionRule {
    List<String> check(LimitBreachException item);
}
