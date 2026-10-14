package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

/** A rule a manual right of use assignment must pass. Check returns its problems, or none. */
public interface ManualRightOfUseAssignmentRule {
    List<String> check(ManualRightOfUseAssignment item);
}
