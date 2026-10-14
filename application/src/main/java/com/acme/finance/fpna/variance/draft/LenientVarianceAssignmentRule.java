package com.acme.finance.fpna.variance.draft;

import java.util.List;

/** A rule a lenient variance assignment must pass. Check returns its problems, or none. */
public interface LenientVarianceAssignmentRule {
    List<String> check(LenientVarianceAssignment item);
}
