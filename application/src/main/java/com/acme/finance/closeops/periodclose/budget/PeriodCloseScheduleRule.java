package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

/** A rule a period close schedule must pass. Check returns its problems, or none. */
public interface PeriodCloseScheduleRule {
    List<String> check(PeriodCloseSchedule item);
}
