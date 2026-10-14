package com.acme.finance.revrec.schedule.metric;

import java.util.List;

/** A rule a capped schedule bundle must pass. Check returns its problems, or none. */
public interface CappedScheduleBundleRule {
    List<String> check(CappedScheduleBundle item);
}
