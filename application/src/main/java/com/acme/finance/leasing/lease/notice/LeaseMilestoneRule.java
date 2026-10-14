package com.acme.finance.leasing.lease.notice;

import java.util.List;

/** A rule a lease milestone must pass. Check returns its problems, or none. */
public interface LeaseMilestoneRule {
    List<String> check(LeaseMilestone item);
}
