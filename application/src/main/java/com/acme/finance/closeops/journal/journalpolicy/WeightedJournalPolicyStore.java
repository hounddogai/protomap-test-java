package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps weighted journal policies by code. */
public interface WeightedJournalPolicyStore {
    Optional<WeightedJournalPolicy> find(String code);

    void save(WeightedJournalPolicy item);

    boolean remove(String code);

    List<WeightedJournalPolicy> list();
}
