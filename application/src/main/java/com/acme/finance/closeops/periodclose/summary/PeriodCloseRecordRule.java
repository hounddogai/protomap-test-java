package com.acme.finance.closeops.periodclose.summary;

import java.util.List;

/** A rule a period close record must pass. Check returns its problems, or none. */
public interface PeriodCloseRecordRule {
    List<String> check(PeriodCloseRecord item);
}
