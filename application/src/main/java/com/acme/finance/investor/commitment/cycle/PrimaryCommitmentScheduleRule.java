package com.acme.finance.investor.commitment.cycle;

import java.util.List;

/** A rule a primary commitment schedule must pass. Check returns its problems, or none. */
public interface PrimaryCommitmentScheduleRule {
    List<String> check(PrimaryCommitmentSchedule item);
}
