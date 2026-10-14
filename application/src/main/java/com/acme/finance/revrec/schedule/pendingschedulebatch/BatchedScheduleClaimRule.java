package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;

/** A rule a batched schedule claim must pass. Check returns its problems, or none. */
public interface BatchedScheduleClaimRule {
    List<String> check(BatchedScheduleClaim item);
}
