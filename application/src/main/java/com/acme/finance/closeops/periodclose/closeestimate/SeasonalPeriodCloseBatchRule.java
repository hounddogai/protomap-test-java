package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.List;

/** A rule a seasonal period close batch must pass. Check returns its problems, or none. */
public interface SeasonalPeriodCloseBatchRule {
    List<String> check(SeasonalPeriodCloseBatch item);
}
