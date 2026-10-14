package com.acme.finance.fpna.variance.baseline;

import java.util.List;

/** A rule a lenient variance milestone must pass. Check returns its problems, or none. */
public interface LenientVarianceMilestoneRule {
    List<String> check(LenientVarianceMilestone item);
}
