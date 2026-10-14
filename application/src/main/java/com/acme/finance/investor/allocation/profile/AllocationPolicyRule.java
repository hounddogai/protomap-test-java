package com.acme.finance.investor.allocation.profile;

import java.util.List;

/** A rule a allocation policy must pass. Check returns its problems, or none. */
public interface AllocationPolicyRule {
    List<String> check(AllocationPolicy item);
}
