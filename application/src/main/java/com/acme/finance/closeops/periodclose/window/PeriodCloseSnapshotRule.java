package com.acme.finance.closeops.periodclose.window;

import java.util.List;

/** A rule a period close snapshot must pass. Check returns its problems, or none. */
public interface PeriodCloseSnapshotRule {
    List<String> check(PeriodCloseSnapshot item);
}
