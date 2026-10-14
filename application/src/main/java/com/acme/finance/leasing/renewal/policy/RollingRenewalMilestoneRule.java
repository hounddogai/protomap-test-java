package com.acme.finance.leasing.renewal.policy;

import java.util.List;

/** A rule a rolling renewal milestone must pass. Check returns its problems, or none. */
public interface RollingRenewalMilestoneRule {
    List<String> check(RollingRenewalMilestone item);
}
