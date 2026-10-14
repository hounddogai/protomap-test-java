package com.acme.finance.revrec.deferral.tier;

import java.util.List;

/** A rule a capped deferral milestone must pass. Check returns its problems, or none. */
public interface CappedDeferralMilestoneRule {
    List<String> check(CappedDeferralMilestone item);
}
