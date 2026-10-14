package com.acme.finance.closeops.periodclose.variance;

import java.util.List;

/** A rule a period close variance must pass. Check returns its problems, or none. */
public interface PeriodCloseVarianceRule {
    List<String> check(PeriodCloseVariance item);
}
