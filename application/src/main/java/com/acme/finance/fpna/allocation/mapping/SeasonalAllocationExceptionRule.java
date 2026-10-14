package com.acme.finance.fpna.allocation.mapping;

import java.util.List;

/** A rule a seasonal allocation exception must pass. Check returns its problems, or none. */
public interface SeasonalAllocationExceptionRule {
    List<String> check(SeasonalAllocationException item);
}
