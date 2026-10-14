package com.acme.finance.investor.allocation.snapshot;

import java.util.List;

/** A rule a legacy allocation snapshot must pass. Check returns its problems, or none. */
public interface LegacyAllocationSnapshotRule {
    List<String> check(LegacyAllocationSnapshot item);
}
