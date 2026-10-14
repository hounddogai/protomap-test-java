package com.acme.finance.fpna.allocation.estimate;

import java.util.List;

/** A rule a allocation schedule must pass. Check returns its problems, or none. */
public interface AllocationScheduleRule {
    List<String> check(AllocationSchedule item);
}
