package com.acme.finance.investor.allocation.allocationassignment;

import java.util.List;

/** A rule a global allocation entry must pass. Check returns its problems, or none. */
public interface GlobalAllocationEntryRule {
    List<String> check(GlobalAllocationEntry item);
}
