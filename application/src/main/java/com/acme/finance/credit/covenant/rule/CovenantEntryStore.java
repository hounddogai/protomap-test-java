package com.acme.finance.credit.covenant.rule;

import java.util.List;
import java.util.Optional;

/** Keeps covenant entries by code. */
public interface CovenantEntryStore {
    Optional<CovenantEntry> find(String code);

    void save(CovenantEntry item);

    boolean remove(String code);

    List<CovenantEntry> list();
}
