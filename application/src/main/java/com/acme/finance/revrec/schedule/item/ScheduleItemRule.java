package com.acme.finance.revrec.schedule.item;

import java.util.List;

/** A rule a schedule item must pass. Check returns its problems, or none. */
public interface ScheduleItemRule {
    List<String> check(ScheduleItem item);
}
