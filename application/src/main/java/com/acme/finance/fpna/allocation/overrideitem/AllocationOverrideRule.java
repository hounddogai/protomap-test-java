package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;

/** A rule a allocation override must pass. Check returns its problems, or none. */
public interface AllocationOverrideRule {
    List<String> check(AllocationOverride item);
}
