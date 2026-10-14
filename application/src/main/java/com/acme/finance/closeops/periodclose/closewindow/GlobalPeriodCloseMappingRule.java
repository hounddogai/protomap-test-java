package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;

/** A rule a global period close mapping must pass. Check returns its problems, or none. */
public interface GlobalPeriodCloseMappingRule {
    List<String> check(GlobalPeriodCloseMapping item);
}
