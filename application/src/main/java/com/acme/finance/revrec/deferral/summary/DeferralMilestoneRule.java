package com.acme.finance.revrec.deferral.summary;

import java.util.List;

/** A rule a deferral milestone must pass. Check returns its problems, or none. */
public interface DeferralMilestoneRule {
    List<String> check(DeferralMilestone item);
}
