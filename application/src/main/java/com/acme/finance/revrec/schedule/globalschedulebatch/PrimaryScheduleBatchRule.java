package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;

/** A rule a primary schedule batch must pass. Check returns its problems, or none. */
public interface PrimaryScheduleBatchRule {
    List<String> check(PrimaryScheduleBatch item);
}
