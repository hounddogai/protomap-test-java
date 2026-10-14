package com.acme.finance.investor.allocation.window;

import java.util.List;

/** A rule a allocation target must pass. Check returns its problems, or none. */
public interface AllocationTargetRule {
    List<String> check(AllocationTarget item);
}
