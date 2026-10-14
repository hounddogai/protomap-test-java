package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

/** A rule a primary allocation exception must pass. Check returns its problems, or none. */
public interface PrimaryAllocationExceptionRule {
    List<String> check(PrimaryAllocationException item);
}
