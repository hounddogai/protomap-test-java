package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

/** A rule a legacy right of use assignment must pass. Check returns its problems, or none. */
public interface LegacyRightOfUseAssignmentRule {
    List<String> check(LegacyRightOfUseAssignment item);
}
