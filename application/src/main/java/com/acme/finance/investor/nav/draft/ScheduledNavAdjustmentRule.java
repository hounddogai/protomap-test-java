package com.acme.finance.investor.nav.draft;

import java.util.List;

/** A rule a scheduled nav adjustment must pass. Check returns its problems, or none. */
public interface ScheduledNavAdjustmentRule {
    List<String> check(ScheduledNavAdjustment item);
}
