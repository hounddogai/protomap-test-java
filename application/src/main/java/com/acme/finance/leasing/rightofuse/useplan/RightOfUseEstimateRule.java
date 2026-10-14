package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

/** A rule a right of use estimate must pass. Check returns its problems, or none. */
public interface RightOfUseEstimateRule {
    List<String> check(RightOfUseEstimate item);
}
