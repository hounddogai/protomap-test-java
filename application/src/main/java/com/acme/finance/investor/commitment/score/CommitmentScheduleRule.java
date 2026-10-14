package com.acme.finance.investor.commitment.score;

import java.util.List;

/** A rule a commitment schedule must pass. Check returns its problems, or none. */
public interface CommitmentScheduleRule {
    List<String> check(CommitmentSchedule item);
}
