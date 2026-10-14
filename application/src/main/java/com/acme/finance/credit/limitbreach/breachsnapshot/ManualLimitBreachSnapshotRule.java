package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.List;

/** A rule a manual limit breach snapshot must pass. Check returns its problems, or none. */
public interface ManualLimitBreachSnapshotRule {
    List<String> check(ManualLimitBreachSnapshot item);
}
