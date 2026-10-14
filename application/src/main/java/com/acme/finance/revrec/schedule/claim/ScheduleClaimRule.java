package com.acme.finance.revrec.schedule.claim;

import java.util.List;

/** A rule a schedule claim must pass. Check returns its problems, or none. */
public interface ScheduleClaimRule {
    List<String> check(ScheduleClaim item);
}
