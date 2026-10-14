package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled limit breach entries by code. */
public interface ScheduledLimitBreachEntryStore {
    Optional<ScheduledLimitBreachEntry> find(String code);

    void save(ScheduledLimitBreachEntry item);

    boolean remove(String code);

    List<ScheduledLimitBreachEntry> list();
}
