package com.acme.finance.closeops.consolidation.digest;

import java.util.List;

/** A rule a consolidation allocation must pass. Check returns its problems, or none. */
public interface ConsolidationAllocationRule {
    List<String> check(ConsolidationAllocation item);
}
