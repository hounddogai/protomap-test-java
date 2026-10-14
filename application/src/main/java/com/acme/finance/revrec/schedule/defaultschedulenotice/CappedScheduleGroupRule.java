package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;

/** A rule a capped schedule group must pass. Check returns its problems, or none. */
public interface CappedScheduleGroupRule {
    List<String> check(CappedScheduleGroup item);
}
