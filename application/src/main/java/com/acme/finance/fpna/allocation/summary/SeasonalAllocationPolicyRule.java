package com.acme.finance.fpna.allocation.summary;

import java.util.List;

/** A rule a seasonal allocation policy must pass. Check returns its problems, or none. */
public interface SeasonalAllocationPolicyRule {
    List<String> check(SeasonalAllocationPolicy item);
}
