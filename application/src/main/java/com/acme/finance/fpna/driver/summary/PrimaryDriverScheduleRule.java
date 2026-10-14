package com.acme.finance.fpna.driver.summary;

import java.util.List;

/** A rule a primary driver schedule must pass. Check returns its problems, or none. */
public interface PrimaryDriverScheduleRule {
    List<String> check(PrimaryDriverSchedule item);
}
