package com.acme.finance.investor.allocation.rule;

import java.util.List;

/** A rule a default allocation policy must pass. Check returns its problems, or none. */
public interface DefaultAllocationPolicyRule {
    List<String> check(DefaultAllocationPolicy item);
}
