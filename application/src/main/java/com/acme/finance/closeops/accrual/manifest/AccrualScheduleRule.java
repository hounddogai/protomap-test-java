package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

/** A rule a accrual schedule must pass. Check returns its problems, or none. */
public interface AccrualScheduleRule {
    List<String> check(AccrualSchedule item);
}
