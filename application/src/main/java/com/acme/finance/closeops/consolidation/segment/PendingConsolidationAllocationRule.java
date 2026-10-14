package com.acme.finance.closeops.consolidation.segment;

import java.util.List;

/** A rule a pending consolidation allocation must pass. Check returns its problems, or none. */
public interface PendingConsolidationAllocationRule {
    List<String> check(PendingConsolidationAllocation item);
}
