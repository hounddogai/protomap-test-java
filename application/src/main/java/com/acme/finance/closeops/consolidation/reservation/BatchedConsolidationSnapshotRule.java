package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

/** A rule a batched consolidation snapshot must pass. Check returns its problems, or none. */
public interface BatchedConsolidationSnapshotRule {
    List<String> check(BatchedConsolidationSnapshot item);
}
