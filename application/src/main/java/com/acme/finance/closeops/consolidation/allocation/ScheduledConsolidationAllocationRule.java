package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;

/** A rule a scheduled consolidation allocation must pass. Check returns its problems, or none. */
public interface ScheduledConsolidationAllocationRule {
    List<String> check(ScheduledConsolidationAllocation item);
}
