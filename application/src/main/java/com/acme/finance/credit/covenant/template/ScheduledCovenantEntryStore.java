package com.acme.finance.credit.covenant.template;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled covenant entries by code. */
public interface ScheduledCovenantEntryStore {
    Optional<ScheduledCovenantEntry> find(String code);

    void save(ScheduledCovenantEntry item);

    boolean remove(String code);

    List<ScheduledCovenantEntry> list();
}
