package com.acme.finance.investor.allocation.variance;

import java.util.List;

/** A rule a allocation override must pass. Check returns its problems, or none. */
public interface AllocationOverrideRule {
    List<String> check(AllocationOverride item);
}
