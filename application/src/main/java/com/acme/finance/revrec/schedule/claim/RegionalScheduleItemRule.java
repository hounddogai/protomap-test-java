package com.acme.finance.revrec.schedule.claim;

import java.util.List;

/** A rule a regional schedule item must pass. Check returns its problems, or none. */
public interface RegionalScheduleItemRule {
    List<String> check(RegionalScheduleItem item);
}
