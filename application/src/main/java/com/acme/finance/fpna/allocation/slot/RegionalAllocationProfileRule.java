package com.acme.finance.fpna.allocation.slot;

import java.util.List;

/** A rule a regional allocation profile must pass. Check returns its problems, or none. */
public interface RegionalAllocationProfileRule {
    List<String> check(RegionalAllocationProfile item);
}
