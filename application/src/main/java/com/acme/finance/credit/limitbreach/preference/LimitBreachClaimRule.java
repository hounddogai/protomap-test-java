package com.acme.finance.credit.limitbreach.preference;

import java.util.List;

/** A rule a limit breach claim must pass. Check returns its problems, or none. */
public interface LimitBreachClaimRule {
    List<String> check(LimitBreachClaim item);
}
