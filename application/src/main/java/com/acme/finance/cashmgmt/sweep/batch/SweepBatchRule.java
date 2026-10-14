package com.acme.finance.cashmgmt.sweep.batch;

import java.util.List;

/** A rule a sweep batch must pass. Check returns its problems, or none. */
public interface SweepBatchRule {
    List<String> check(SweepBatch item);
}
