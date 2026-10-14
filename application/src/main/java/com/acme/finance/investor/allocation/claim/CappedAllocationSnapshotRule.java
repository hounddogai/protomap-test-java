package com.acme.finance.investor.allocation.claim;

import java.util.List;

/** A rule a capped allocation snapshot must pass. Check returns its problems, or none. */
public interface CappedAllocationSnapshotRule {
    List<String> check(CappedAllocationSnapshot item);
}
