package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;

/** A rule a seasonal period close record must pass. Check returns its problems, or none. */
public interface SeasonalPeriodCloseRecordRule {
    List<String> check(SeasonalPeriodCloseRecord item);
}
