package com.acme.finance.closeops.periodclose.closerule;

import java.util.List;

/** A rule a period close threshold must pass. Check returns its problems, or none. */
public interface PeriodCloseThresholdRule {
    List<String> check(PeriodCloseThreshold item);
}
