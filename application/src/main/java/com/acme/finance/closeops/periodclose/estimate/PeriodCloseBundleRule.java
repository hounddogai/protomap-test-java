package com.acme.finance.closeops.periodclose.estimate;

import java.util.List;

/** A rule a period close bundle must pass. Check returns its problems, or none. */
public interface PeriodCloseBundleRule {
    List<String> check(PeriodCloseBundle item);
}
