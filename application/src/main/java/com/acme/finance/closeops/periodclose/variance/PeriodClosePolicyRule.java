package com.acme.finance.closeops.periodclose.variance;

import java.util.List;

/** A rule a period close policy must pass. Check returns its problems, or none. */
public interface PeriodClosePolicyRule {
    List<String> check(PeriodClosePolicy item);
}
