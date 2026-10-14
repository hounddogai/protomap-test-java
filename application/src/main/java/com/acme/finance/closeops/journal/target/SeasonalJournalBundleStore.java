package com.acme.finance.closeops.journal.target;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal journal bundles by code. */
public interface SeasonalJournalBundleStore {
    Optional<SeasonalJournalBundle> find(String code);

    void save(SeasonalJournalBundle item);

    boolean remove(String code);

    List<SeasonalJournalBundle> list();
}
