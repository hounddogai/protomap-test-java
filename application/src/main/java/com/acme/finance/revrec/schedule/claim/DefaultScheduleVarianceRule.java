package com.acme.finance.revrec.schedule.claim;

import java.util.List;

/** A rule a default schedule variance must pass. Check returns its problems, or none. */
public interface DefaultScheduleVarianceRule {
    List<String> check(DefaultScheduleVariance item);
}
