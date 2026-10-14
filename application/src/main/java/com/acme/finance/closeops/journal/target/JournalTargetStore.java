package com.acme.finance.closeops.journal.target;

import java.util.List;
import java.util.Optional;

/** Keeps journal targets by code. */
public interface JournalTargetStore {
    Optional<JournalTarget> find(String code);

    void save(JournalTarget item);

    boolean remove(String code);

    List<JournalTarget> list();
}
