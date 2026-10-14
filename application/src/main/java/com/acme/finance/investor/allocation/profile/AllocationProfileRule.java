package com.acme.finance.investor.allocation.profile;

import java.util.List;

/** A rule a allocation profile must pass. Check returns its problems, or none. */
public interface AllocationProfileRule {
    List<String> check(AllocationProfile item);
}
