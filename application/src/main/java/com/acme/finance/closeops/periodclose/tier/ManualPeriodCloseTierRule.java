package com.acme.finance.closeops.periodclose.tier;

import java.util.List;

/** A rule a manual period close tier must pass. Check returns its problems, or none. */
public interface ManualPeriodCloseTierRule {
    List<String> check(ManualPeriodCloseTier item);
}
