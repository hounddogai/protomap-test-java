package com.acme.finance.closeops.periodclose.score;

import java.util.List;

/** A rule a legacy period close batch must pass. Check returns its problems, or none. */
public interface LegacyPeriodCloseBatchRule {
    List<String> check(LegacyPeriodCloseBatch item);
}
