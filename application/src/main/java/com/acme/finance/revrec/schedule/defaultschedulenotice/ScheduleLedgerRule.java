package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;

/** A rule a schedule ledger must pass. Check returns its problems, or none. */
public interface ScheduleLedgerRule {
    List<String> check(ScheduleLedger item);
}
