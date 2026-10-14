package com.acme.finance.closeops.reconciliation.group;

import java.util.List;

/** A rule a rolling reconciliation segment must pass. Check returns its problems, or none. */
public interface RollingReconciliationSegmentRule {
    List<String> check(RollingReconciliationSegment item);
}
