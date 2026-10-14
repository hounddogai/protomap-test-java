package com.acme.finance.fpna.allocation.summary;

import java.util.List;

/** A rule a rolling allocation summary must pass. Check returns its problems, or none. */
public interface RollingAllocationSummaryRule {
    List<String> check(RollingAllocationSummary item);
}
