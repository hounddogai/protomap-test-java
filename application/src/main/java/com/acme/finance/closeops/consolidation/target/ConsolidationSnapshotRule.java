package com.acme.finance.closeops.consolidation.target;

import java.util.List;

/** A rule a consolidation snapshot must pass. Check returns its problems, or none. */
public interface ConsolidationSnapshotRule {
    List<String> check(ConsolidationSnapshot item);
}
