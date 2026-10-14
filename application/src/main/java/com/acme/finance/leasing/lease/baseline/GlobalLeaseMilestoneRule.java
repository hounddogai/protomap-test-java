package com.acme.finance.leasing.lease.baseline;

import java.util.List;

/** A rule a global lease milestone must pass. Check returns its problems, or none. */
public interface GlobalLeaseMilestoneRule {
    List<String> check(GlobalLeaseMilestone item);
}
