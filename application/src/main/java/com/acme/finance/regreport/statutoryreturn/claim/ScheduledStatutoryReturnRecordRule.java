package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;

/** A rule a scheduled statutory return record must pass. Check returns its problems, or none. */
public interface ScheduledStatutoryReturnRecordRule {
    List<String> check(ScheduledStatutoryReturnRecord item);
}
