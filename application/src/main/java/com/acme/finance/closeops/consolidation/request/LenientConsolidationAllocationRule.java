package com.acme.finance.closeops.consolidation.request;

import java.util.List;

/** A rule a lenient consolidation allocation must pass. Check returns its problems, or none. */
public interface LenientConsolidationAllocationRule {
    List<String> check(LenientConsolidationAllocation item);
}
