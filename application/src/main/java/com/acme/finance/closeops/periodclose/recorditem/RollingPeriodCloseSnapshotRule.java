package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;

/** A rule a rolling period close snapshot must pass. Check returns its problems, or none. */
public interface RollingPeriodCloseSnapshotRule {
    List<String> check(RollingPeriodCloseSnapshot item);
}
