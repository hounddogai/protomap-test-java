package com.acme.finance.regreport.filing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled filing ledgers by code. */
public interface ScheduledFilingLedgerStore {
    Optional<ScheduledFilingLedger> find(String code);

    void save(ScheduledFilingLedger item);

    boolean remove(String code);

    List<ScheduledFilingLedger> list();
}
