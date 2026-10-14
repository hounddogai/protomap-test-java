package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;

/** A rule a rolling right of use milestone must pass. Check returns its problems, or none. */
public interface RollingRightOfUseMilestoneRule {
    List<String> check(RollingRightOfUseMilestone item);
}
