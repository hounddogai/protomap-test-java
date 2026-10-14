package com.acme.finance.revrec.schedule.group;

import java.util.List;

/** A rule a schedule group must pass. Check returns its problems, or none. */
public interface ScheduleGroupRule {
    List<String> check(ScheduleGroup item);
}
