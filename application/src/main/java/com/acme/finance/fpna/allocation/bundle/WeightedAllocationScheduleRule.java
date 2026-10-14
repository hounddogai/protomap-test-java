package com.acme.finance.fpna.allocation.bundle;

import java.util.List;

/** A rule a weighted allocation schedule must pass. Check returns its problems, or none. */
public interface WeightedAllocationScheduleRule {
    List<String> check(WeightedAllocationSchedule item);
}
