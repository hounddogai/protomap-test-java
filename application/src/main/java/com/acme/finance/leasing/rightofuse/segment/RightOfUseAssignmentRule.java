package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;

/** A rule a right of use assignment must pass. Check returns its problems, or none. */
public interface RightOfUseAssignmentRule {
    List<String> check(RightOfUseAssignment item);
}
