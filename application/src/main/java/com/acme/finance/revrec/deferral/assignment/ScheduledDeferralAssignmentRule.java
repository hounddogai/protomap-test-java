package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

/** A rule a scheduled deferral assignment must pass. Check returns its problems, or none. */
public interface ScheduledDeferralAssignmentRule {
    List<String> check(ScheduledDeferralAssignment item);
}
