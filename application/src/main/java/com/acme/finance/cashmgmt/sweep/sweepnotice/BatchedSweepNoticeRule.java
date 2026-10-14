package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;

/** A rule a batched sweep notice must pass. Check returns its problems, or none. */
public interface BatchedSweepNoticeRule {
    List<String> check(BatchedSweepNotice item);
}
