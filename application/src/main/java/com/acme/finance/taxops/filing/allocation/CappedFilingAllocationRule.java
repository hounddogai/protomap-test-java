package com.acme.finance.taxops.filing.allocation;

import java.util.List;

/** A rule a capped filing allocation must pass. Check returns its problems, or none. */
public interface CappedFilingAllocationRule {
    List<String> check(CappedFilingAllocation item);
}
