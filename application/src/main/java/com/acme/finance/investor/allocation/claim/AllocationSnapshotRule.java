package com.acme.finance.investor.allocation.claim;

import java.util.List;

/** A rule a allocation snapshot must pass. Check returns its problems, or none. */
public interface AllocationSnapshotRule {
    List<String> check(AllocationSnapshot item);
}
