package com.acme.finance.investor.allocation.window;

import java.util.List;

/** A rule a allocation window must pass. Check returns its problems, or none. */
public interface AllocationWindowRule {
    List<String> check(AllocationWindow item);
}
