package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;

/** A rule a strict period close batch must pass. Check returns its problems, or none. */
public interface StrictPeriodCloseBatchRule {
    List<String> check(StrictPeriodCloseBatch item);
}
