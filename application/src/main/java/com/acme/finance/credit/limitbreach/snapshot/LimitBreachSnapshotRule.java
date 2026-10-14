package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;

/** A rule a limit breach snapshot must pass. Check returns its problems, or none. */
public interface LimitBreachSnapshotRule {
    List<String> check(LimitBreachSnapshot item);
}
