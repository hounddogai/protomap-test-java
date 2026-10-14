package com.acme.finance.revrec.schedule.rollup;

import java.util.List;

/** A rule a adaptive schedule variance must pass. Check returns its problems, or none. */
public interface AdaptiveScheduleVarianceRule {
    List<String> check(AdaptiveScheduleVariance item);
}
