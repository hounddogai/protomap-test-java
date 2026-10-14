package com.acme.finance.closeops.journal.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps journal bundles by code. */
public interface JournalBundleStore {
    Optional<JournalBundle> find(String code);

    void save(JournalBundle item);

    boolean remove(String code);

    List<JournalBundle> list();
}
