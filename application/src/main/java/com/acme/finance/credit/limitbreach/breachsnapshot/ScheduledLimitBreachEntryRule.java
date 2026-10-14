package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.List;

/** A rule a scheduled limit breach entry must pass. Check returns its problems, or none. */
public interface ScheduledLimitBreachEntryRule {
    List<String> check(ScheduledLimitBreachEntry item);
}
