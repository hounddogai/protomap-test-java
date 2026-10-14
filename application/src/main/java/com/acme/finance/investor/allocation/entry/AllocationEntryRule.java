package com.acme.finance.investor.allocation.entry;

import java.util.List;

/** A rule a allocation entry must pass. Check returns its problems, or none. */
public interface AllocationEntryRule {
    List<String> check(AllocationEntry item);
}
