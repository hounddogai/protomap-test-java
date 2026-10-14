package com.acme.finance.investor.allocation.cycle;

import java.util.List;

/** A rule a allocation batch must pass. Check returns its problems, or none. */
public interface AllocationBatchRule {
    List<String> check(AllocationBatch item);
}
