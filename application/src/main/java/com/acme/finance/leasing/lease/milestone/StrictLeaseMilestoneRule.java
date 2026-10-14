package com.acme.finance.leasing.lease.milestone;

import java.util.List;

/** A rule a strict lease milestone must pass. Check returns its problems, or none. */
public interface StrictLeaseMilestoneRule {
    List<String> check(StrictLeaseMilestone item);
}
