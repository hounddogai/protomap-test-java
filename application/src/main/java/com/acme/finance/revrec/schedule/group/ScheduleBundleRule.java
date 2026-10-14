package com.acme.finance.revrec.schedule.group;

import java.util.List;

/** A rule a schedule bundle must pass. Check returns its problems, or none. */
public interface ScheduleBundleRule {
    List<String> check(ScheduleBundle item);
}
