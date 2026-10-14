package com.acme.finance.revrec.schedule.group;

import java.util.List;

/** A rule a schedule preference must pass. Check returns its problems, or none. */
public interface SchedulePreferenceRule {
    List<String> check(SchedulePreference item);
}
