package com.acme.finance.closeops.periodclose.rollup;

import java.util.List;

/** A rule a period close rollup must pass. Check returns its problems, or none. */
public interface PeriodCloseRollupRule {
    List<String> check(PeriodCloseRollup item);
}
