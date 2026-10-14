package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;

/** A rule a right of use variance must pass. Check returns its problems, or none. */
public interface RightOfUseVarianceRule {
    List<String> check(RightOfUseVariance item);
}
