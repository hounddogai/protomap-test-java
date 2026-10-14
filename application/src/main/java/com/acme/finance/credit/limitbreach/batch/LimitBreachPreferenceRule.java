package com.acme.finance.credit.limitbreach.batch;

import java.util.List;

/** A rule a limit breach preference must pass. Check returns its problems, or none. */
public interface LimitBreachPreferenceRule {
    List<String> check(LimitBreachPreference item);
}
