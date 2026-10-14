package com.acme.finance.taxops.withholding.schedule;

import java.util.List;

/** A rule a rolling withholding schedule must pass. Check returns its problems, or none. */
public interface RollingWithholdingScheduleRule {
    List<String> check(RollingWithholdingSchedule item);
}
