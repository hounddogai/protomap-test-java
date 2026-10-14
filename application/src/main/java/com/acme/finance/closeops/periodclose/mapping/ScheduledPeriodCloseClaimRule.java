package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;

/** A rule a scheduled period close claim must pass. Check returns its problems, or none. */
public interface ScheduledPeriodCloseClaimRule {
    List<String> check(ScheduledPeriodCloseClaim item);
}
