package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.List;

/** A rule a deferral assignment must pass. Check returns its problems, or none. */
public interface DeferralAssignmentRule {
    List<String> check(DeferralAssignment item);
}
