package com.acme.finance.leasing.rightofuse.request;

import java.util.List;

/** A rule a global right of use milestone must pass. Check returns its problems, or none. */
public interface GlobalRightOfUseMilestoneRule {
    List<String> check(GlobalRightOfUseMilestone item);
}
