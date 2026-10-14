package com.acme.finance.fpna.allocation.policy;

import java.util.List;

/** A rule a allocation baseline must pass. Check returns its problems, or none. */
public interface AllocationBaselineRule {
    List<String> check(AllocationBaseline item);
}
