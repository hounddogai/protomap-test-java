package com.acme.finance.investor.allocation.claim;

import java.util.List;

/** A rule a allocation claim must pass. Check returns its problems, or none. */
public interface AllocationClaimRule {
    List<String> check(AllocationClaim item);
}
