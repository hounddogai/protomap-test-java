package com.acme.finance.revrec.schedule.batch;

import java.util.List;

/** A rule a schedule override must pass. Check returns its problems, or none. */
public interface ScheduleOverrideRule {
    List<String> check(ScheduleOverride item);
}
