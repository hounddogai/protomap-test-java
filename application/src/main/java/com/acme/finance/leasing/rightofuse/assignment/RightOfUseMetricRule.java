package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

/** A rule a right of use metric must pass. Check returns its problems, or none. */
public interface RightOfUseMetricRule {
    List<String> check(RightOfUseMetric item);
}
