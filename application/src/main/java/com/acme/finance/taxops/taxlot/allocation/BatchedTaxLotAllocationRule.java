package com.acme.finance.taxops.taxlot.allocation;

import java.util.List;

/** A rule a batched tax lot allocation must pass. Check returns its problems, or none. */
public interface BatchedTaxLotAllocationRule {
    List<String> check(BatchedTaxLotAllocation item);
}
