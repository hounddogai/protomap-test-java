package com.acme.finance.fpna.allocation.allocationslot;

import java.util.List;

/** A rule a fallback allocation override must pass. Check returns its problems, or none. */
public interface FallbackAllocationOverrideRule {
    List<String> check(FallbackAllocationOverride item);
}
