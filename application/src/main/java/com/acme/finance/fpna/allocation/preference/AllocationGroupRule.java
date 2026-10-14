package com.acme.finance.fpna.allocation.preference;

import java.util.List;

/** A rule a allocation group must pass. Check returns its problems, or none. */
public interface AllocationGroupRule {
    List<String> check(AllocationGroup item);
}
