package com.acme.finance.credit.rating.cycle;

import java.util.List;

/** A rule a scheduled rating summary must pass. Check returns its problems, or none. */
public interface ScheduledRatingSummaryRule {
    List<String> check(ScheduledRatingSummary item);
}
