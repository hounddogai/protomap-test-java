package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;

/** A rule a fallback consolidation allocation must pass. Check returns its problems, or none. */
public interface FallbackConsolidationAllocationRule {
    List<String> check(FallbackConsolidationAllocation item);
}
