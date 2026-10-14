package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.List;

/** A rule a seasonal period close allocation must pass. Check returns its problems, or none. */
public interface SeasonalPeriodCloseAllocationRule {
    List<String> check(SeasonalPeriodCloseAllocation item);
}
