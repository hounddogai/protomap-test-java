package com.acme.finance.revrec.schedule.threshold;

import java.util.List;

/** A rule a primary schedule preference must pass. Check returns its problems, or none. */
public interface PrimarySchedulePreferenceRule {
    List<String> check(PrimarySchedulePreference item);
}
