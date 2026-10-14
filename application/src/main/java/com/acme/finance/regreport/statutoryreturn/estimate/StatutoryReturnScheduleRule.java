package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;

/** A rule a statutory return schedule must pass. Check returns its problems, or none. */
public interface StatutoryReturnScheduleRule {
    List<String> check(StatutoryReturnSchedule item);
}
