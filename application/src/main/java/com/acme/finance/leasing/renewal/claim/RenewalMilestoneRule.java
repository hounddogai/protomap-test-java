package com.acme.finance.leasing.renewal.claim;

import java.util.List;

/** A rule a renewal milestone must pass. Check returns its problems, or none. */
public interface RenewalMilestoneRule {
    List<String> check(RenewalMilestone item);
}
