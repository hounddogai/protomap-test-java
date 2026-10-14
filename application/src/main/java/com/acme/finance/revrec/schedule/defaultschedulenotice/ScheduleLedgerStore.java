package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;
import java.util.Optional;

/** Keeps schedule ledgers by code. */
public interface ScheduleLedgerStore {
    Optional<ScheduleLedger> find(String code);

    void save(ScheduleLedger item);

    boolean remove(String code);

    List<ScheduleLedger> list();
}
