package com.acme.finance.leasing.rightofuse.allocation;

import java.util.List;

/** A rule a scheduled right of use metric must pass. Check returns its problems, or none. */
public interface ScheduledRightOfUseMetricRule {
    List<String> check(ScheduledRightOfUseMetric item);
}
