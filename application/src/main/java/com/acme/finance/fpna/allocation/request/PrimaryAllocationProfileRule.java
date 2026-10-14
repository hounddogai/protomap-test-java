package com.acme.finance.fpna.allocation.request;

import java.util.List;

/** A rule a primary allocation profile must pass. Check returns its problems, or none. */
public interface PrimaryAllocationProfileRule {
    List<String> check(PrimaryAllocationProfile item);
}
