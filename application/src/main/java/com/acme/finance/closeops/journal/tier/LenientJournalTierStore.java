package com.acme.finance.closeops.journal.tier;

import java.util.List;
import java.util.Optional;

/** Keeps lenient journal tiers by code. */
public interface LenientJournalTierStore {
    Optional<LenientJournalTier> find(String code);

    void save(LenientJournalTier item);

    boolean remove(String code);

    List<LenientJournalTier> list();
}
