package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;

/** A rule a seasonal schedule batch must pass. Check returns its problems, or none. */
public interface SeasonalScheduleBatchRule {
    List<String> check(SeasonalScheduleBatch item);
}
