package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;

/** A rule a scheduled tax return record must pass. Check returns its problems, or none. */
public interface ScheduledTaxReturnRecordRule {
    List<String> check(ScheduledTaxReturnRecord item);
}
