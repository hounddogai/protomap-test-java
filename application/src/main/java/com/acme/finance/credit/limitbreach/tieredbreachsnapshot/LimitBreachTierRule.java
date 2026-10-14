package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.List;

/** A rule a limit breach tier must pass. Check returns its problems, or none. */
public interface LimitBreachTierRule {
    List<String> check(LimitBreachTier item);
}
