package com.acme.finance.investor.distribution.slot;

import java.util.List;

/** A rule a distribution schedule must pass. Check returns its problems, or none. */
public interface DistributionScheduleRule {
    List<String> check(DistributionSchedule item);
}
