package com.acme.finance.fpna.allocation.window;

import java.util.List;

/** A rule a batched allocation group must pass. Check returns its problems, or none. */
public interface BatchedAllocationGroupRule {
    List<String> check(BatchedAllocationGroup item);
}
