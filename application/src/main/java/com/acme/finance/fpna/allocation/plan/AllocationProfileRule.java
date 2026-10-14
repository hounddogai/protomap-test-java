package com.acme.finance.fpna.allocation.plan;

import java.util.List;

/** A rule a allocation profile must pass. Check returns its problems, or none. */
public interface AllocationProfileRule {
    List<String> check(AllocationProfile item);
}
