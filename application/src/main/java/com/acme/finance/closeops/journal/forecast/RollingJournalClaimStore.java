package com.acme.finance.closeops.journal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps rolling journal claims by code. */
public interface RollingJournalClaimStore {
    Optional<RollingJournalClaim> find(String code);

    void save(RollingJournalClaim item);

    boolean remove(String code);

    List<RollingJournalClaim> list();
}
