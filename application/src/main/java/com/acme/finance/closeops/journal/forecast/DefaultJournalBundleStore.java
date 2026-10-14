package com.acme.finance.closeops.journal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps default journal bundles by code. */
public interface DefaultJournalBundleStore {
    Optional<DefaultJournalBundle> find(String code);

    void save(DefaultJournalBundle item);

    boolean remove(String code);

    List<DefaultJournalBundle> list();
}
