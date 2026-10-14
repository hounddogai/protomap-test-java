package com.acme.finance.investor.allocation.entry;

import java.util.List;

/** A rule a allocation mapping must pass. Check returns its problems, or none. */
public interface AllocationMappingRule {
    List<String> check(AllocationMapping item);
}
