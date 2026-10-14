package com.acme.finance.revrec.schedule.batch;

import java.util.List;

/** A rule a schedule batch must pass. Check returns its problems, or none. */
public interface ScheduleBatchRule {
    List<String> check(ScheduleBatch item);
}
