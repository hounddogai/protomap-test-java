package com.acme.finance.fpna.allocation.profile;

import java.util.List;

/** A rule a capped allocation profile must pass. Check returns its problems, or none. */
public interface CappedAllocationProfileRule {
    List<String> check(CappedAllocationProfile item);
}
