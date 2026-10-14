package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

/** A rule a schedule allocation must pass. Check returns its problems, or none. */
public interface ScheduleAllocationRule {
    List<String> check(ScheduleAllocation item);
}
