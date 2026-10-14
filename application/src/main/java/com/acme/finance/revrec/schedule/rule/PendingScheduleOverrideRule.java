package com.acme.finance.revrec.schedule.rule;

import java.util.List;

/** A rule a pending schedule override must pass. Check returns its problems, or none. */
public interface PendingScheduleOverrideRule {
    List<String> check(PendingScheduleOverride item);
}
