package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;

/** A rule a right of use milestone must pass. Check returns its problems, or none. */
public interface RightOfUseMilestoneRule {
    List<String> check(RightOfUseMilestone item);
}
