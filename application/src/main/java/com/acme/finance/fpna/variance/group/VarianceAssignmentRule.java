package com.acme.finance.fpna.variance.group;

import java.util.List;

/** A rule a variance assignment must pass. Check returns its problems, or none. */
public interface VarianceAssignmentRule {
    List<String> check(VarianceAssignment item);
}
