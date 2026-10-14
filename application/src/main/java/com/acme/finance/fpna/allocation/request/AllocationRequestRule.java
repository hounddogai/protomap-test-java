package com.acme.finance.fpna.allocation.request;

import java.util.List;

/** A rule a allocation request must pass. Check returns its problems, or none. */
public interface AllocationRequestRule {
    List<String> check(AllocationRequest item);
}
