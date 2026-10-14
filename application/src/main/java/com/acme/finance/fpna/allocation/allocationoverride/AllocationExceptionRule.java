package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.List;

/** A rule a allocation exception must pass. Check returns its problems, or none. */
public interface AllocationExceptionRule {
    List<String> check(AllocationException item);
}
